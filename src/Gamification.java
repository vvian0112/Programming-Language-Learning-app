// Programming Language Learning App - Gamification Module (TMF 2954 Project)
// Creator: Member 3 (Vivian Ostavia, 101298)
// Purpose: Manages gamification features, including points, stars, badges,
// lesson completion rewards, and quiz performance rewards.

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.io.*;

public class Gamification implements GamificationActions, QuizListener {

    private int totalPoints;
    private int totalStars;
    private int completedLessons;
    private final String DATA_FILE = "gamification.txt";
    private List<String> unlockedBadges;
    private Set<String> completedLessonIds;

    // Constructor
    public Gamification() {

        totalPoints = 0;
        totalStars = 0;
        completedLessons = 0;
        unlockedBadges = new ArrayList<>();
        completedLessonIds = new HashSet<>();

        loadProgress();

    }

    // Award 10 points for completing a new lesson
    @Override
    public void completeLesson(String lessonId) {

        if (lessonId == null || lessonId.trim().isEmpty()) {
            return;
        }

        // Prevent duplicate lesson rewards
        if (completedLessonIds.contains(lessonId)) {
            System.out.println("Lesson already completed!");
            return;
        }

        completedLessonIds.add(lessonId);
        completedLessons++;
        totalPoints += 10;

        checkLessonBadges();

        System.out.println("Lesson completed! +10 points.");
        saveProgress();
    }

    // Award quiz points and bonus points
    @Override
    public void processQuizResult(QuizResult result) {

        if (result == null || result.getTotal() <= 0) {
            return;
        }

        double percentage = result.getPercentage();
        // Award quiz completion points
        totalPoints += 5;
        // Award bonus points
        if (percentage == 100) {
            totalPoints += 30;
        } else if (percentage >= 80) {
            totalPoints += 20;
        }

        // Calculate stars
        int earnedStars = 0;

        if (percentage >= 80) {
            earnedStars = 3;
        } else if (percentage >= 60) {
            earnedStars = 2;
        } else if (percentage >= 40) {
            earnedStars = 1;
        }

        checkQuizBadges(percentage);

        // Accumulate stars
        totalStars += earnedStars;

        System.out.println("Quiz completed!");
        System.out.println("Score: " + percentage + "%");
        System.out.println("Points earned: " + (totalPoints));
        System.out.println("Stars earned: " + earnedStars);
        System.out.println("Total stars: " + totalStars);

        saveProgress();
    }

    // Get total points
    @Override
    public int getTotalPoints() {
        return totalPoints;
    }

    // Get total stars
    @Override
    public int getTotalStars() {
        return totalStars;
    }

    // Get unlocked badges
    @Override
    public List<String> getUnlockedBadges() {
        return new ArrayList<>(unlockedBadges);
    }

    // Receive notification when quiz is completed
    @Override
    public void onQuizFinished(QuizResult result) {
        processQuizResult(result);
    }

    private void checkLessonBadges() {

        if (completedLessons >= 1) {
            unlockBadge("First Step");
        }

        if (completedLessons >= 5) {
            unlockBadge("Bookworm");
        }

        if (completedLessons >= 10) {
            unlockBadge("Java Explorer");
        }
    }

    private void checkQuizBadges(double percentage) {

        if (percentage >= 80) {
            unlockBadge("Quiz Master");
        }

        if (percentage == 100) {
            unlockBadge("Perfect Star");
        }
    }

    private void unlockBadge(String badgeName) {

        if (!unlockedBadges.contains(badgeName)) {
            unlockedBadges.add(badgeName);

            System.out.println("Congratulations!");
            System.out.println("Badge unlocked: " + badgeName);
        }
    }

    private void saveProgress() {

        try (PrintWriter writer = new PrintWriter(
                new FileWriter(DATA_FILE))) {

            writer.println(totalPoints);
            writer.println(totalStars);
            writer.println(completedLessons);

            // Save completed lesson IDs
            for (String lessonId : completedLessonIds) {
                writer.println("LESSON:" + lessonId);
            }

            // Save unlocked badges
            for (String badge : unlockedBadges) {
                writer.println("BADGE:" + badge);
            }

        } catch (IOException e) {
            System.out.println("Error saving gamification progress: "
                    + e.getMessage());
        }
    }

    private void loadProgress() {

        File file = new File(DATA_FILE);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            totalPoints = Integer.parseInt(reader.readLine());
            totalStars = Integer.parseInt(reader.readLine());
            completedLessons = Integer.parseInt(reader.readLine());

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.startsWith("LESSON:")) {
                    completedLessonIds.add(
                            line.substring(7));
                }

                else if (line.startsWith("BADGE:")) {
                    unlockedBadges.add(
                            line.substring(6));
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading gamification progress: "
                    + e.getMessage());
        }
    }

}
