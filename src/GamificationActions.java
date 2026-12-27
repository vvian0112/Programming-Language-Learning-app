// Programming Language Learning App - Gamification Interface (TMF 2954 Project)
// Creator: Member 3 (Vivian Ostavia, 101298)
// Purpose: Defines the operations for managing lesson completion, quiz results,
// points, stars, and unlocked badges.

import java.util.List;

public interface GamificationActions {

    void completeLesson(String lessonId);
    void processQuizResult(QuizResult result);
    int getTotalPoints();
    int getTotalStars();
    List<String> getUnlockedBadges();
}