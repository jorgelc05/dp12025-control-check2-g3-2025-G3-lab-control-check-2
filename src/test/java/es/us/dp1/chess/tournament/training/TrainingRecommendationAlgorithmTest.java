package es.us.dp1.chess.tournament.training;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

public class TrainingRecommendationAlgorithmTest {

    private TrainingRecommendationAlgorithm algorithm;

    @BeforeEach
    void requireConfiguredAlgorithm() {
        assumeTrue(algorithm != null, "The algorithm is configured by Test5");
    }

    @Test
    void recommendsBasicRulesBelow15PercentIncludingMatchesWithoutAWinner() {
        assertEquals(
            Set.of(TrainingType.BASIC_RULES),
            algorithm.recommendTrainingsForUser(4)
        );
    }

    @Test
    void recommendsOpeningsAndClosingsForIntermediateWinRate() {
        assertEquals(
            Set.of(TrainingType.OPENING, TrainingType.CLOSING),
            algorithm.recommendTrainingsForUser(5)
        );
    }

    @Test
    void returnsNoRecommendationsWhenWinsAreAtLeastLosses() {
        assertEquals(Set.of(), algorithm.recommendTrainingsForUser(6));
    }

    @Test
    void recommendsBasicRulesWhenPlayerHasNoMatches() {
        assertEquals(
            Set.of(TrainingType.BASIC_RULES),
            algorithm.recommendTrainingsForUser(7)
        );
    }

    public void setAlgorithm(TrainingRecommendationAlgorithm value) {
        this.algorithm = value;
    }
}
