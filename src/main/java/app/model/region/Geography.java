package app.model.region;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Geography {

    private String landscapeType;
    private List<String> mountains;
    private String climate;
    private int averageElevationM;
}
