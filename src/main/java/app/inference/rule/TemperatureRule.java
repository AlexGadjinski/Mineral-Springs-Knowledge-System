package app.inference.rule;

import app.model.spring.MineralSpring;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class TemperatureRule implements MineralSpringRule {
    private final Integer maxTemperature;
    private final Integer minTemperature;

    @Override
    public Optional<String> isSatisfiedBy(MineralSpring spring) {

        return spring.getTemperature() >= minTemperature && spring.getMineralization() <= maxTemperature
                ? Optional.of("Температурата е в желания диапазон: %d°C - %d°C".formatted(minTemperature, maxTemperature))
                : Optional.empty();
    }
}
