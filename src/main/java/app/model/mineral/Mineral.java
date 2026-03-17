package app.model.mineral;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Mineral {

    private String id;
    private String name;
    private String chemicalSymbol;
    private String description;
    private List<String> treatsDiseases;
}
