package app.inference.rule;

import app.model.mineral.Mineral;
import app.model.spring.MineralSpring;
import lombok.RequiredArgsConstructor;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class MineralRule implements MineralSpringRule {
    private final List<String> mineralIds;
    private final List<Mineral> minerals;

    @Override
    public Optional<String> isSatisfiedBy(MineralSpring spring) {
        
        if (!new HashSet<>(spring.getMinerals()).containsAll(mineralIds)) {
            return Optional.empty();
        }

        String mineralNames = minerals.stream()
                .filter(m -> mineralIds.contains(m.getId()))
                .map(Mineral::getName)
                .collect(Collectors.joining(", "));

        String reason = "Съдържа избраните минерали: %s.".formatted(mineralNames);
        return Optional.of(reason);
    }
}
