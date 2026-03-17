package app.inference.rule;

import app.model.spring.MineralSpring;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class MineralizationRule implements MineralSpringRule {
    private final Double minMineralization;
    private final Double maxMineralization;

    @Override
    public Optional<String> isSatisfiedBy(MineralSpring spring) {

        return spring.getMineralization() >= minMineralization && spring.getMineralization() <= maxMineralization
                ? Optional.of("Минерализацията е в желания диапазон: %.1f - %.1f".formatted(minMineralization, maxMineralization))
                : Optional.empty();
    }
}
