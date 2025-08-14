package project.nationsapi.service;

import org.springframework.stereotype.Service;
import project.nationsapi.dto.LanguageDTO;
import project.nationsapi.entity.CountryLanguage;
import project.nationsapi.repository.CountryLanguageRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CountryLanguageService {

    private final CountryLanguageRepository countryLanguageRepository;

    public CountryLanguageService(CountryLanguageRepository countryLanguageRepository) {
        this.countryLanguageRepository = countryLanguageRepository;
    }

    public List<LanguageDTO> findLanguagesByCountryId(Long countryId) {
        return countryLanguageRepository.findByCountry_CountryId(countryId)
                .stream()
                .map(cl -> new LanguageDTO(
                        cl.getLanguage().getName(),
                        cl.getOfficial()
                ))
                .collect(Collectors.toList());
    }
}
