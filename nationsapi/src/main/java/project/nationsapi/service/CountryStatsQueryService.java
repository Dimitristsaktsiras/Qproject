package project.nationsapi.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import project.nationsapi.dto.CountryRegionStatsRowDTO;
import project.nationsapi.repository.CountryStatsRepository;

@Service
public class CountryStatsQueryService {

    private final CountryStatsRepository repo;

    public CountryStatsQueryService(CountryStatsRepository repo) {
        this.repo = repo;
    }

    public Page<CountryRegionStatsRowDTO> search(Integer regionId, Integer yearFrom, Integer yearTo, Pageable pageable) {
        return repo.searchRegionCountryStats(regionId, yearFrom, yearTo, pageable)
                .map(row -> new CountryRegionStatsRowDTO(
                        (String)  row[0],                            // continent_name
                        (String)  row[1],                            // region_name
                        (String)  row[2],                            // country_name
                        (Integer) row[3],                            // year
                        row[4] == null ? null : ((Number) row[4]).longValue(),    // population
                        row[5] == null ? null : ((Number) row[5]).doubleValue()   // gdp
                ));
    }
}
