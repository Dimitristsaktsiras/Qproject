package project.nationsapi.controller;

import project.nationsapi.dto.CountryBasicDTO;
import project.nationsapi.dto.CountryDTO;
import project.nationsapi.dto.LanguageDTO;
import project.nationsapi.entity.Country;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import project.nationsapi.service.CountryLanguageService;
import project.nationsapi.service.CountryService;


import java.util.List;

@RestController
@RequestMapping("/api/countries")
@CrossOrigin(origins = "*")
public class CountryController {

    @Autowired
    private CountryService countryService;
    @Autowired
    private CountryLanguageService countryLanguageService;
    @Autowired
    private project.nationsapi.service.CountryStatsService countryStatsService;
    @Autowired
    private project.nationsapi.service.CountryStatsQueryService countryStatsQueryService;
    @Autowired
    private project.nationsapi.service.RegionService regionService;

    @GetMapping("/basic")
    public List<CountryBasicDTO> getAllCountriesBasic() {
        return countryService.findAllBasicCountries();
    }

    @GetMapping("/{id}")
    public CountryDTO getCountryById(@PathVariable Long id) {
        Country country = countryService.findById(id);
        return country != null ? convertToDTO(country) : null;
    }


    @GetMapping("/{countryId}/languages")
    public List<LanguageDTO> getLanguagesByCountry(@PathVariable Long countryId) {
        return countryLanguageService.findLanguagesByCountryId(countryId);
    }
    @GetMapping("/max-gdp-population")
    public java.util.List<project.nationsapi.dto.CountryMaxRatioDTO> getMaxGdpPerPopulation() {
        return countryStatsService.findMaxGdpPerPopulationPerCountry();
    }

    @GetMapping("/filter")
    public org.springframework.data.domain.Page<project.nationsapi.dto.CountryRegionStatsRowDTO> filterCountries(
            @RequestParam(required = false) Integer regionId,
            @RequestParam(required = false) Integer yearFrom,
            @RequestParam(required = false) Integer yearTo,
            org.springframework.data.domain.Pageable pageable) {

        return countryStatsQueryService.search(regionId, yearFrom, yearTo, pageable);
    }
    @GetMapping("/regions")
    public java.util.List<project.nationsapi.dto.RegionOptionDTO> listRegions() {
        return regionService.listOptions();
    }


    // Μέθοδος μετατροπής Entity -> DTO
    private CountryDTO convertToDTO(Country country) {
        return new CountryDTO(
                country.getCountryId(),
                country.getName(),
                country.getArea(),
                country.getNationalDay(),
                country.getCountryCode2(),
                country.getCountryCode3(),
                country.getRegionId()
        );
    }
}
