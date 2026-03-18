package app.service;

import app.exception.ResourceNotFoundException;
import app.model.mineral.Mineral;
import app.repository.MineralRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MineralService {
    private final MineralRepository mineralRepository;

    public List<Mineral> getAllMinerals() {
        return mineralRepository.findAll();
    }

    public Mineral getMineralById(String mineralId) {
        return mineralRepository.findById(mineralId)
                .orElseThrow(() -> new ResourceNotFoundException("Mineral with id [%s] does not exist.".formatted(mineralId)));
    }
}
