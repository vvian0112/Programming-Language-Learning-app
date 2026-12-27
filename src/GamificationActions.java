
// Programming Language Learning App - Gamification Interface (TMF 2954 Project)
// Creator: Vivian Ostavia (101298)
// Purpose: Defines the operations for managing lesson completion, quiz results,
// points, stars, and unlock badge
// Tester: Yashini

import java.util.List;

public interface GamificationActions {

    void completeLesson(String lessonId);
    void processQuizResult(QuizResult result);
    int getTotalPoints();
    int getTotalStars();
    int getCompletedLessons();
    List<String> getUnlockedBadges();
}
