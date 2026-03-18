package app.service;

import app.exception.ResourceNotFoundException;
import app.model.spring.MineralSpring;
import app.repository.MineralSpringRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MineralSpringService {
    private final MineralSpringRepository mineralSpringRepository;

    public List<MineralSpring> getAllMineralSprings() {
        return mineralSpringRepository.findAll();
    }

    public MineralSpring getMineralSpringById(String mineralSpringId) {
        return mineralSpringRepository.findById(mineralSpringId)
                .orElseThrow(() -> new ResourceNotFoundException("Mineral spring with id [%s] does not exist.".formatted(mineralSpringId)));
    }
}
