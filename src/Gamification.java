
// Programming Language Learning App - Gamification Module (TMF 2954 Project)
// Creator: Vivian Ostavia (101298)
// Purpose: Manages gamification features, including points, stars, badges,
// lesson completion rewards, quiz performance rewards, and saved user progress.
// Tester: Yashini

import java.util.ArrayList;
import java.util.Base64;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;

public class Gamification implements GamificationActions, QuizListener {

    private int totalPoints;
    private int totalStars;
    private int completedLessons;
    private final File dataFile;
    private final List<String> unlockedBadges;
    private final Set<String> completedLessonIds;
    // Default constructor for independent testing
    public Gamification() {
        this("default");
    }

    // Overloaded constructor for individual user progress
    public Gamification(String username) {

        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Username cannot be empty.");
        }

        String normalizedUsername = username.trim().toLowerCase(Locale.ROOT);
        String encodedUsername = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(
                        normalizedUsername.getBytes(StandardCharsets.UTF_8));
        dataFile = new File(
                "gamification_" + encodedUsername + ".txt");
        totalPoints = 0;
        totalStars = 0;
        completedLessons = 0;
        unlockedBadges = new ArrayList<>();
        completedLessonIds = new HashSet<>();
        loadProgress();
    }

    @Override
    public void completeLesson(String lessonId) {

        if (lessonId == null || lessonId.trim().isEmpty()) {
            return;
        }
        String normalizedId = lessonId.trim();
        if (!completedLessonIds.add(normalizedId)) {
            System.out.println("Lesson already completed!");
            return;
        }

        completedLessons = completedLessonIds.size();
        totalPoints += 10;
        checkLessonBadges();
        System.out.println("Lesson completed! +10 points.");
        saveProgress();
    }

    // Award quiz points and bonus points
    @Override
    public void processQuizResult(QuizResult result) {

        if (result == null
                || result.getTotal() <= 0
                || result.getCorrect() < 0
                || result.getCorrect() > result.getTotal()) {
            return;
        }

        double percentage = result.getPercentage();
        if (Double.isNaN(percentage)
                || Double.isInfinite(percentage)
                || percentage < 0
                || percentage > 100) {
            return;
        }

        int earnedPoints = 5;
        if (percentage >= 100) {
            earnedPoints += 30;
        } else if (percentage >= 80) {
            earnedPoints += 20;
        }

        totalPoints += earnedPoints;
        int earnedStars = 0;
        if (percentage >= 80) {
            earnedStars = 3;
        } else if (percentage >= 60) {
            earnedStars = 2;
        } else if (percentage >= 40) {
            earnedStars = 1;
        }

        totalStars += earnedStars;
        checkQuizBadges(percentage);
        System.out.println("Quiz completed!");
        System.out.println("Score: " + percentage + "%");
        System.out.println("Points earned: " + earnedPoints);
        System.out.println("Total points: " + totalPoints);
        System.out.println("Stars earned: " + earnedStars);
        System.out.println("Total stars: " + totalStars);
        saveProgress();
    }

    @Override
    public int getTotalPoints() {
        return totalPoints;
    }

    @Override
    public int getTotalStars() {
        return totalStars;
    }

    public int getLevel() {
        return Math.min(5, (totalPoints / 50) + 1);
    }

    public String getLevelTitle() {
        switch (getLevel()) {
            case 1:
                return "Java Beginner";
            case 2:
                return "Java Learner";
            case 3:
                return "Java Explorer";
            case 4:
                return "Java Master";
            case 5:
                return "Java Champion";
            default:
                return "Java Beginner";
        }
    }

    @Override
    public int getCompletedLessons() {
        return completedLessons;
    }

    @Override
    public List<String> getUnlockedBadges() {
        return new ArrayList<>(unlockedBadges);
    }

    public boolean isLessonCompleted(String lessonId) {

        return lessonId != null
                && completedLessonIds.contains(lessonId.trim());
    }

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
        if (percentage >= 100) {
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

        try (BufferedWriter writer = Files.newBufferedWriter(
                dataFile.toPath(),
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE)) {
            writer.write(String.valueOf(totalPoints));
            writer.newLine();
            writer.write(String.valueOf(totalStars));
            writer.newLine();
            writer.write(String.valueOf(completedLessons));
            writer.newLine();
            for (String lessonId : completedLessonIds) {
                writer.write("LESSON:" + lessonId);
                writer.newLine();
            }

            for (String badge : unlockedBadges) {
                writer.write("BADGE:" + badge);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println(
                    "Error saving gamification progress: "
                            + e.getMessage());
        }
    }

    private void loadProgress() {

        if (!dataFile.exists()) {
            return;
        }

        Set<String> loadedLessonIds = new HashSet<>();
        List<String> loadedBadges = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(
                dataFile.toPath(), StandardCharsets.UTF_8)) {
            int loadedPoints = Integer.parseInt(reader.readLine());
            int loadedStars = Integer.parseInt(reader.readLine());
            int loadedLessons = Integer.parseInt(reader.readLine());
            if (loadedPoints < 0
                    || loadedStars < 0
                    || loadedLessons < 0) {
                throw new NumberFormatException(
                        "Negative progress values are not allowed.");
            }

            String line;
            while ((line = reader.readLine()) != null) {

                if (line.startsWith("LESSON:")) {

                    String lessonId = line.substring(7).trim();
                    if (!lessonId.isEmpty()) {
                        loadedLessonIds.add(lessonId);
                    }

                } else if (line.startsWith("BADGE:")) {

                    String badge = line.substring(6).trim();
                    if (!badge.isEmpty()
                            && !loadedBadges.contains(badge)) {
                        loadedBadges.add(badge);
                    }
                }
            }

            if (loadedLessons != loadedLessonIds.size()) {
                throw new IOException(
                        "Saved lesson count does not match lesson records.");
            }

            totalPoints = loadedPoints;
            totalStars = loadedStars;
            completedLessons = loadedLessons;

            completedLessonIds.addAll(loadedLessonIds);
            unlockedBadges.addAll(loadedBadges);

        } catch (IOException | NumberFormatException
                | NullPointerException e) {

            System.out.println(
                    "Error loading gamification progress: "
                            + e.getMessage());
        }
    }
}
