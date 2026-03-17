package app;

import app.orchestrator.RecommendationOrchestrator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Main implements CommandLineRunner {

    private final RecommendationOrchestrator recommendationOrchestrator;

    public Main(RecommendationOrchestrator recommendationOrchestrator) {
        this.recommendationOrchestrator = recommendationOrchestrator;
    }

    @Override
    public void run(String... args) throws Exception {

//        recommendationOrchestrator.recommend(null);
    }
}
