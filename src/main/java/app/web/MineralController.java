package app.web;

import app.model.mineral.Mineral;
import app.service.MineralService;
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
@RequestMapping("/api/v1/minerals")
public class MineralController {
    private final MineralService mineralService;

    @GetMapping
    public ResponseEntity<List<Mineral>> getAllMinerals() {

        List<Mineral> minerals = mineralService.getAllMinerals();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(minerals);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mineral> getMineralById(@PathVariable String id) {

        Mineral mineral = mineralService.getMineralById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(mineral);
    }
}
