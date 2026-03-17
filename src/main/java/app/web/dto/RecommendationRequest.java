package app.web.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Builder
@Getter
@Setter
public class RecommendationRequest {

    private String diseaseId;
    private String diseaseName;
    private List<String> mineralIds;
    private List<String> mineralNames;
    private String regionId;
    private String regionName;
    private Integer minTemperature;
    private Integer maxTemperature;
    private Double minMineralization;
    private Double maxMineralization;
}
