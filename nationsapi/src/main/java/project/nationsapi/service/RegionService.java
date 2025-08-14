package project.nationsapi.service;

import org.springframework.stereotype.Service;
import project.nationsapi.dto.RegionOptionDTO;
import project.nationsapi.entity.Region;
import project.nationsapi.repository.RegionRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RegionService {

    private final RegionRepository repo;

    public RegionService(RegionRepository repo) {
        this.repo = repo;
    }

    public List<RegionOptionDTO> listOptions() {
        return repo.findAllByOrderByNameAsc().stream()
                .map(r -> new RegionOptionDTO(r.getRegionId(), r.getName()))
                .collect(Collectors.toList());
    }

}
