package app.model.classification;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MineralizationClassification extends Classification {

    private int minValue;
    private int maxValue;
    private String unit;
}
