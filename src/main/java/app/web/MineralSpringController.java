package app.web;

import app.model.spring.MineralSpring;
import app.service.MineralSpringService;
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
@RequestMapping("/api/v1/springs")
public class MineralSpringController {
    private final MineralSpringService mineralSpringService;

    @GetMapping
    public ResponseEntity<List<MineralSpring>> getAllSprings() {

        List<MineralSpring> mineralSprings = mineralSpringService.getAllMineralSprings();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(mineralSprings);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MineralSpring> getSpringById(@PathVariable String id) {

        MineralSpring mineralSpring = mineralSpringService.getMineralSpringById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(mineralSpring);
    }
}
