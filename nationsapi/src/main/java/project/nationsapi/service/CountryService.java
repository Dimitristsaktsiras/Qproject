package project.nationsapi.service;

import project.nationsapi.dto.CountryBasicDTO;
import project.nationsapi.dto.LanguageDTO;
import project.nationsapi.entity.Country;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import project.nationsapi.repository.CountryRepository;

import java.util.List;

@Service
public class CountryService {

    @Autowired
    private CountryRepository countryRepository;

    public List<Country> findAllCountries() {
        return countryRepository.findAll();
    }

    public Country findById(Long id) {
        return countryRepository.findById(id).orElse(null);
    }

    public List<CountryBasicDTO> findAllBasicInfo() {
        return countryRepository.findAllBasicInfo();
    }
    public List<CountryBasicDTO> findAllBasicCountries() {
        return countryRepository.findAllBasicInfo();
    }

}
