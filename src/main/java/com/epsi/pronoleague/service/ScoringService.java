package com.epsi.pronoleague.service;

import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class ScoringService {

    public int computePoints(
            int predictedTeamScore,
            int predictedOpponentScore,
            int actualTeamScore,
            int actualOpponentScore) {

        validateScore(predictedTeamScore);
        validateScore(predictedOpponentScore);
        validateScore(actualTeamScore);
        validateScore(actualOpponentScore);

        if (predictedTeamScore == actualTeamScore
                && predictedOpponentScore == actualOpponentScore) {
            return 3;
        }

        MatchOutcome predictedOutcome =
                outcome(predictedTeamScore, predictedOpponentScore);

        MatchOutcome actualOutcome =
                outcome(actualTeamScore, actualOpponentScore);

        return predictedOutcome == actualOutcome ? 1 : 0;
    }

    public boolean canSubmitPrediction(
            Instant kickoff,
            Instant now) {

        return now.isBefore(kickoff);
    }

    private void validateScore(int score) {

        if (score < 0) {
            throw new IllegalArgumentException(
                    "Score must be greater than or equal to 0"
            );
        }
    }

    private MatchOutcome outcome(int teamScore, int opponentScore) {

        if (teamScore > opponentScore) {
            return MatchOutcome.WIN;
        }

        if (teamScore < opponentScore) {
            return MatchOutcome.LOSS;
        }

        return MatchOutcome.DRAW;
    }

    private enum MatchOutcome {
        WIN,
        DRAW,
        LOSS
    }
}