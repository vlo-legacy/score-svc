package vn.f19.truecaller.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.app.common.enums.SpamLevel;
import vn.f19.truecaller.app.domain.entity.Score;
import vn.f19.truecaller.app.domain.event.ScoreCalculatedEvent;
import vn.f19.truecaller.app.repository.ScoreRepository;

import java.util.Arrays;

@Service
@RequiredArgsConstructor
public class ScoreCalculationApplicationService {
    private final ScoreRepository scoreRepository;

    public ScoreCalculatedEvent calculateScore(String phone, double newScore) {
        Score score = scoreRepository.findByPhone(phone)
                .orElse(new Score(phone));

        double finalScore = score.getScore() - 0; // TODO: Implement score calculation logic
        SpamLevel spamLevel = Arrays.stream(SpamLevel.values())
                .filter(level -> level.getMinScore() > finalScore)
                .findFirst()
                .orElse(SpamLevel.NORMAL);

        score.setScore(finalScore);
        score.setLevel(spamLevel.getLevel());
        scoreRepository.save(score);

        return new ScoreCalculatedEvent(
            phone,
            null, // TODO: Add fullName if needed
            null, // TODO: Add transactionId if needed
            finalScore,
            spamLevel
        );
    }
} 