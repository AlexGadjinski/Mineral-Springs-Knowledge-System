package app.web;

import app.model.region.Region;
import app.service.RegionService;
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
@RequestMapping("/api/v1/regions")
public class RegionController {
    private final RegionService regionService;

    @GetMapping
    public ResponseEntity<List<Region>> getAllRegions() {

        List<Region> regions = regionService.getAllRegions();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(regions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Region> getRegionById(@PathVariable String id) {

        Region region = regionService.getRegionById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(region);
    }
}
