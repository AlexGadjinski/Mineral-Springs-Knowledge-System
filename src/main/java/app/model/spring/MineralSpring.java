package app.model.spring;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class MineralSpring {

    private String id;
    private String name;
    private String region;
    private String city;

    private String description;
    private Location location;

    private int temperature;
    private double flowRate;
    private double mineralization;

    private List<String> minerals;
    private List<String> chemicalClassifications;
    private List<String> gasClassifications;

    private boolean romanUsage;
    private String knownSince;
    private String history;

    private List<String> spaResorts;
}
