package app.loader;

import app.model.disease.Disease;
import app.model.mineral.Mineral;
import app.model.region.Region;
import app.model.spring.MineralSpring;
import app.repository.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class YamlKnowledgeLoader {
    private final DiseaseRepository diseaseRepository;
    private final MineralRepository mineralRepository;
    private final RegionRepository regionRepository;
    private final MineralSpringRepository mineralSpringRepository;
    private final ChemicalClassificationRepository chemicalClassificationRepository;
    private final GasClassificationRepository gasClassificationRepository;
    private final MedicalClassificationRepository medicalClassificationRepository;
    private final MineralizationClassificationRepository mineralizationClassificationRepository;
    private final TemperatureClassificationRepository temperatureClassificationRepository;

    private final ObjectMapper yamlMapper = new ObjectMapper(new YAMLFactory());
    private final PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();

    @PostConstruct
    public void loadKnowledge() throws Exception {

        diseaseRepository.saveAll(loadDirectory("knowledge/diseases", Disease.class));
        mineralRepository.saveAll(loadDirectory("knowledge/minerals", Mineral.class));
        regionRepository.saveAll(loadDirectory("knowledge/regions", Region.class));
        mineralSpringRepository.saveAll(loadDirectory("knowledge/springs", MineralSpring.class));

        chemicalClassificationRepository.saveAll(
                loadFile("knowledge/classifications/chemical-classifications.yaml", new TypeReference<>() {}));
        gasClassificationRepository.saveAll(
                loadFile("knowledge/classifications/gas-classifications.yaml", new TypeReference<>() {}));
        medicalClassificationRepository.saveAll(
                loadFile("knowledge/classifications/medical-classifications.yaml", new TypeReference<>() {}));
        mineralizationClassificationRepository.saveAll(
                loadFile("knowledge/classifications/mineralization-classifications.yaml", new TypeReference<>() {}));
        temperatureClassificationRepository.saveAll(
                loadFile("knowledge/classifications/temperature-classifications.yaml", new TypeReference<>() {}));

        log.info("Knowledge base successfully loaded.");
    }

    private <T> Map<String, T> loadDirectory(String path, Class<T> type) throws Exception {

        Map<String, T> result = new HashMap<>();

        Resource[] resources = resolver.getResources("classpath:" + path + "/*.yaml");

        for (Resource resource : resources) {
            try (InputStream is = resource.getInputStream()) {

                T object = yamlMapper.readValue(is, type);

                String id = resource.getFilename().replace(".yaml", "");
                result.put(id, object);
            }
        }
        return result;
    }

    private <T> Map<String, T> loadFile(String path, TypeReference<Map<String, T>> type) throws Exception {

        ClassPathResource resource = new ClassPathResource(path);

        try (InputStream is = resource.getInputStream()) {
            return yamlMapper.readValue(is, type);
        }
    }
}
