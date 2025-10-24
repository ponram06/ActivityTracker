package services;

import model.Goal;

/**
 * FeedbackSystem provides motivational messages based on goal progress
 * Demonstrates: Interfaces, Conditional Logic
 */
public class FeedbackSystem implements FeedbackProvider {
    
    // Get feedback message based on progress percentage
    @Override
    public String getFeedbackMessage(double progressPercentage) {
        if (progressPercentage < 30) {
            return "Keep going, small steps count! 💪";
        } else if (progressPercentage >= 30 && progressPercentage < 70) {
            return "You're making good progress! Keep it up! 🌟";
        } else if (progressPercentage >= 70 && progressPercentage < 100) {
            return "You're doing great! Almost there! 🚀";
        } else {
            return "Congratulations! Goal completed! 🎉";
        }
    }
    
    // Get feedback for a specific goal
    public String getFeedbackForGoal(Goal goal) {
        if (goal == null) {
            return "No goal selected for feedback.";
        }
        
        double progressPercentage = goal.getProgressPercentage();
        String message = getFeedbackMessage(progressPercentage);
        
        return "Goal: " + goal.getGoalName() + "\n" +
               "Progress: " + String.format("%.1f", progressPercentage) + "%\n" +
               "Message: " + message;
    }
    
    // Get general motivational message
    public String getGeneralMotivation() {
        String[] motivationalQuotes = {
            "Success is the sum of small efforts repeated day in and day out.",
            "The only impossible journey is the one you never begin.",
            "Don't watch the clock; do what it does. Keep going.",
            "Believe you can and you're halfway there.",
            "It always seems impossible until it's done.",
            "The future depends on what you do today.",
            "Success is not final, failure is not fatal: it is the courage to continue that counts."
        };
        
        int randomIndex = (int) (Math.random() * motivationalQuotes.length);
        return motivationalQuotes[randomIndex];
    }
    
    // Get encouragement based on overall progress
    public String getOverallEncouragement(double averageProgress, int totalGoals, int completedGoals) {
        StringBuilder message = new StringBuilder();
        message.append("📊 Your Progress Summary:\n");
        message.append("Total Goals: ").append(totalGoals).append("\n");
        message.append("Completed Goals: ").append(completedGoals).append("\n");
        message.append("Average Progress: ").append(String.format("%.1f", averageProgress)).append("%\n\n");
        
        if (totalGoals == 0) {
            message.append("Start by setting your first goal! 🎯");
        } else if (averageProgress < 25) {
            message.append("Every expert was once a beginner. Keep pushing forward! 💪");
        } else if (averageProgress < 50) {
            message.append("You're building momentum! Stay consistent! 🌟");
        } else if (averageProgress < 75) {
            message.append("Great progress! You're more than halfway there! 🚀");
        } else {
            message.append("Outstanding work! You're crushing your goals! 🏆");
        }
        
        return message.toString();
    }
}

/**
 * Interface for feedback providers
 * Demonstrates: Interfaces
 */
interface FeedbackProvider {
    String getFeedbackMessage(double progressPercentage);
}
