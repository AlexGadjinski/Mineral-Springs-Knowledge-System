package app.inference.rule;

import app.model.spring.MineralSpring;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class RegionRule implements MineralSpringRule {
    private final String regionId;
    private final String regionName;

    @Override
    public Optional<String> isSatisfiedBy(MineralSpring spring) {

        return spring.getRegion().equals(regionId)
                ? Optional.of("Намира се в избрания регион: %s.".formatted(regionName))
                : Optional.empty();
    }
}
