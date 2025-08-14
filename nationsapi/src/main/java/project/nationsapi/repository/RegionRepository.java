package project.nationsapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import project.nationsapi.entity.Region;

import java.util.List;

public interface RegionRepository extends JpaRepository<Region, Integer> {


    List<Region> findAllByOrderByNameAsc();


    @Query(value = "SELECT region_id, name FROM regions ORDER BY name", nativeQuery = true)
    List<Object[]> findAllRegionOptions();
}
