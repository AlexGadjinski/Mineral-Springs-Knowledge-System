package app.web.dto;

import app.model.spring.MineralSpring;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
@Getter
public class RecommendationResponse {

    private MineralSpring mineralSpring;
    private List<String> reasons;
}
