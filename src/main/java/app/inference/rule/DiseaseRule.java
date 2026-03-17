package app.inference.rule;

import app.model.mineral.Mineral;
import app.model.spring.MineralSpring;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class DiseaseRule implements MineralSpringRule {
    private final String diseaseId;
    private final String diseaseName;
    private final List<Mineral> minerals;

    @Override
    public Optional<String> isSatisfiedBy(MineralSpring spring) {

        List<String> matchedMinerals = minerals.stream()
                .filter(m -> m.getTreatsDiseases().contains(diseaseId))
                .filter(m -> spring.getMinerals().contains(m.getId()))
                .map(Mineral::getName)
                .toList();

        if (matchedMinerals.isEmpty()) {
            return Optional.empty();
        }

        String reason = "Препоръчва се при %s, тъй като съдържа %s.".formatted(diseaseName, String.join(", ", matchedMinerals));
        return Optional.of(reason);
    }
}
