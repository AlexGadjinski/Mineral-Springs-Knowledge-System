package app.model.region;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Region {

    private String id;
    private String name;
    private String description;
    private Geography geography;

    private List<String> majorCities;
    private List<String> tourismHighlights;

}
