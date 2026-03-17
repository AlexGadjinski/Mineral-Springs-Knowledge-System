package app.web;

import app.orchestrator.RecommendationOrchestrator;
import app.web.dto.RecommendationRequest;
import app.web.dto.RecommendationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/recommendations")
public class RecommendationController {
    private final RecommendationOrchestrator recommendationOrchestrator;

    @GetMapping
    public ResponseEntity<List<RecommendationResponse>> getRecommendations(
            @RequestParam(name = "diseaseId", required = false) String diseaseId,
            @RequestParam(name = "mineralIds", required = false) List<String> mineralIds,
            @RequestParam(name = "regionId", required = false) String regionId,
            @RequestParam(name = "minTemperature", required = false) Integer minTemperature,
            @RequestParam(name = "maxTemperature", required = false) Integer maxTemperature,
            @RequestParam(name = "minMineralization", required = false) Double minMineralization,
            @RequestParam(name = "maxMineralization", required = false) Double maxMineralization
    ) {

        RecommendationRequest recommendationRequest = RecommendationRequest.builder()
                .diseaseId(diseaseId)
                .mineralIds(mineralIds)
                .regionId(regionId)
                .minTemperature(minTemperature)
                .maxTemperature(maxTemperature)
                .minMineralization(minMineralization)
                .maxMineralization(maxMineralization)
                .build();
        List<RecommendationResponse> recommendations = recommendationOrchestrator.recommend(recommendationRequest);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(recommendations);
    }
}
