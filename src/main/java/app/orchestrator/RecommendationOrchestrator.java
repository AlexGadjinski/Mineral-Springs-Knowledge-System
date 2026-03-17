package app.orchestrator;

import app.inference.rule.MineralSpringRule;
import app.inference.engine.RuleEngine;
import app.model.disease.Disease;
import app.model.mineral.Mineral;
import app.model.region.Region;
import app.model.spring.MineralSpring;
import app.service.DiseaseService;
import app.service.MineralService;
import app.service.MineralSpringService;
import app.service.RegionService;
import app.web.dto.RecommendationRequest;
import app.web.dto.RecommendationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RecommendationOrchestrator {
    private final DiseaseService diseaseService;
    private final MineralService mineralService;
    private final MineralSpringService mineralSpringService;
    private final RegionService regionService;
    private final RuleEngine ruleEngine;

    public List<RecommendationResponse> recommend(RecommendationRequest request) {

        enrichRecommendationRequest(request);

        List<Mineral> minerals = mineralService.getAllMinerals();
        List<MineralSpringRule> rules = ruleEngine.createRules(request, minerals);

        List<RecommendationResponse> recommendations = new ArrayList<>();

        for (MineralSpring mineralSpring : mineralSpringService.getAllMineralSprings()) {
            List<String> reasons = new ArrayList<>();
            boolean satisfied = true;

            for (MineralSpringRule rule : rules) {
                Optional<String> reason = rule.isSatisfiedBy(mineralSpring);

                if (reason.isEmpty()) {
                    satisfied = false;
                    break;
                }
                reasons.add(reason.get());
            }
            if (satisfied && !reasons.isEmpty()) {
                RecommendationResponse recommendation = RecommendationResponse.builder()
                        .mineralSpring(mineralSpring)
                        .reasons(reasons)
                        .build();
                recommendations.add(recommendation);
            }
        }

        return recommendations;
    }

    public void enrichRecommendationRequest(RecommendationRequest request) {

        if (request.getDiseaseId() != null) {
            Disease disease = diseaseService.getDiseaseById(request.getDiseaseId());
            request.setDiseaseName(disease.getName());
        }

        if (request.getRegionId() != null) {
            Region region = regionService.getRegionById(request.getRegionId());
            request.setRegionName(region.getName());
        }
    }
}
