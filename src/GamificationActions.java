// Main class for the Gamification Elements.
// Creator: Vivian Ostavia (101298)
// Tester: 

import java.util.List;

public interface GamificationActions {

    void completeLesson(String lessonId);

    void processQuizResult(QuizResult result);

    int getTotalPoints();

    int getTotalStars();

    List<String> getUnlockedBadges();
}