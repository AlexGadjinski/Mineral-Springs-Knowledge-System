package app.model.classification;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TemperatureClassification extends Classification {

    private int minTemperature;
    private int maxTemperature;
    private String unit;
}
