package project.nationsapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.nationsapi.entity.CountryLanguage;
import project.nationsapi.entity.CountryLanguageId;
import java.util.List;

public interface CountryLanguageRepository extends JpaRepository<CountryLanguage, CountryLanguageId> {

    List<CountryLanguage> findByCountry_CountryId(Long countryId);

}
