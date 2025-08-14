package project.nationsapi.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import project.nationsapi.entity.CountryStats;

import java.util.List;

public interface CountryStatsRepository extends JpaRepository<CountryStats, Long> {

    // ===== Task 3: Filter με regions + year range + pagination =====
    @Query(
            value = """
            SELECT co.name        AS continent_name,
                   r.name         AS region_name,
                   c.name         AS country_name,
                   cs.year        AS year,
                   cs.population  AS population,
                   cs.gdp         AS gdp
            FROM country_stats cs
            JOIN countries c    ON c.country_id = cs.country_id
            JOIN regions r      ON r.region_id   = c.region_id
            JOIN continents co  ON co.continent_id = r.continent_id
            WHERE (:regionId IS NULL OR r.region_id = :regionId)
              AND (:yearFrom IS NULL OR cs.year >= :yearFrom)
              AND (:yearTo   IS NULL OR cs.year <= :yearTo)
            ORDER BY co.name, r.name, c.name, cs.year
            """,
            countQuery = """
            SELECT COUNT(*)
            FROM country_stats cs
            JOIN countries c    ON c.country_id = cs.country_id
            JOIN regions r      ON r.region_id   = c.region_id
            JOIN continents co  ON co.continent_id = r.continent_id
            WHERE (:regionId IS NULL OR r.region_id = :regionId)
              AND (:yearFrom IS NULL OR cs.year >= :yearFrom)
              AND (:yearTo   IS NULL OR cs.year <= :yearTo)
            """,
            nativeQuery = true
    )
    Page<Object[]> searchRegionCountryStats(Integer regionId, Integer yearFrom, Integer yearTo, Pageable pageable);


    // ===== Task 2: Max GDP/Population ανά χώρα (1 γραμμή/χώρα) =====
    @Query(
            value = """
            SELECT t.name          AS name,
                   t.country_code3 AS countryCode3,
                   t.year          AS year,
                   t.population    AS population,
                   t.gdp           AS gdp
            FROM (
                SELECT c.name,
                       c.country_code3,
                       cs.year,
                       cs.population,
                       cs.gdp,
                       ROW_NUMBER() OVER (
                         PARTITION BY cs.country_id
                         ORDER BY (1.0 * cs.gdp / NULLIF(cs.population, 0)) DESC,
                                  cs.year DESC
                       ) AS rn
                FROM country_stats cs
                JOIN countries c ON c.country_id = cs.country_id
                WHERE cs.population IS NOT NULL AND cs.gdp IS NOT NULL
            ) t
            WHERE t.rn = 1
            ORDER BY t.name ASC
            """,
            nativeQuery = true
    )
    List<Object[]> findMaxGdpPerPopulationPerCountryRows();
}
