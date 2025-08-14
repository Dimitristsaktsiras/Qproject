package project.nationsapi.service;

import org.springframework.stereotype.Service;
import project.nationsapi.dto.CountryMaxRatioDTO;
import project.nationsapi.repository.CountryStatsRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CountryStatsService {

    private final CountryStatsRepository repo;

    public CountryStatsService(CountryStatsRepository repo) {
        this.repo = repo;
    }

    public List<CountryMaxRatioDTO> findMaxGdpPerPopulationPerCountry() {
        return repo.findMaxGdpPerPopulationPerCountryRows()
                .stream()
                .map(r -> new CountryMaxRatioDTO(
                        (String)  r[0],                          // name
                        (String)  r[1],                          // countryCode3
                        (Integer) r[2],                          // year
                        r[3] == null ? null : ((Number) r[3]).longValue(),   // population
                        r[4] == null ? null : ((Number) r[4]).doubleValue()  // gdp
                ))
                .collect(Collectors.toList());
    }
}
