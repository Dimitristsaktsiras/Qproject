package project.nationsapi.repository;

import project.nationsapi.dto.CountryBasicDTO;
import project.nationsapi.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CountryRepository extends JpaRepository<Country, Long> {

    @Query("SELECT new project.nationsapi.dto.CountryBasicDTO(c.name, c.area, c.countryCode2) FROM Country c ORDER BY c.name ASC")
    List<CountryBasicDTO> findAllBasicInfo();

}
