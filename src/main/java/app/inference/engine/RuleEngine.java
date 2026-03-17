package app.inference.engine;

import app.inference.rule.*;
import app.model.mineral.Mineral;
import app.web.dto.RecommendationRequest;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@DependsOn("yamlKnowledgeLoader")
public class RuleEngine {

    public List<MineralSpringRule> createRules(RecommendationRequest request, List<Mineral> minerals) {

        List<MineralSpringRule> rules = new ArrayList<>();

        if (request.getDiseaseId() != null) {
            rules.add(new DiseaseRule(request.getDiseaseId(), request.getDiseaseName(), minerals));
        }

        if (request.getMineralIds() != null && !request.getMineralIds().isEmpty()) {
            rules.add(new MineralRule(request.getMineralIds(), minerals));
        }

        if (request.getRegionId() != null) {
            rules.add(new RegionRule(request.getRegionId(), request.getRegionName()));
        }

        if (request.getMinMineralization() != null && request.getMaxMineralization() != null) {
            rules.add(new MineralizationRule(request.getMinMineralization(), request.getMaxMineralization()));
        }

        if (request.getMinTemperature() != null && request.getMaxTemperature() != null) {
            rules.add(new TemperatureRule(request.getMinTemperature(), request.getMaxTemperature()));
        }

        return rules;
    }
}
