package app.web;

import app.model.disease.Disease;
import app.service.DiseaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/diseases")
public class DiseaseController {
    private final DiseaseService diseaseService;

    @GetMapping
    public ResponseEntity<List<Disease>> getAllDiseases() {

        List<Disease> diseases = diseaseService.getAllDiseases();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(diseases);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Disease> getDiseaseById(@PathVariable String id) {

        Disease disease = diseaseService.getDiseaseById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(disease);
    }
}
