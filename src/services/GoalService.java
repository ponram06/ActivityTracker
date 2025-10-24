package services;

import model.Goal;
import model.User;
import utils.FileUtils;
import java.util.ArrayList;

/**
 * GoalService handles all goal-related operations
 * Demonstrates: Classes, Methods, Exception Handling
 */
public class GoalService {
    private User currentUser;
    private FileUtils fileUtils;
    
    public GoalService() {
        this.currentUser = new User("Default User");
        this.fileUtils = new FileUtils();
        loadGoalsFromFile();
    }
    
    // Add a new goal
    public boolean addGoal(String goalName, String category, double target) {
        try {
            if (goalName == null || goalName.trim().isEmpty()) {
                throw new IllegalArgumentException("Goal name cannot be empty");
            }
            if (target <= 0) {
                throw new IllegalArgumentException("Target must be greater than 0");
            }
            
            Goal newGoal = new Goal(goalName.trim(), category, target);
            currentUser.addGoal(newGoal);
            saveGoalsToFile();
            return true;
        } catch (Exception e) {
            System.out.println("Error adding goal: " + e.getMessage());
            return false;
        }
    }
    
    // Update progress of a goal
    public boolean updateProgress(String goalName, double newProgress) {
        try {
            Goal goal = currentUser.findGoal(goalName);
            if (goal == null) {
                throw new IllegalArgumentException("Goal not found: " + goalName);
            }
            if (newProgress < 0 || newProgress > 100) {
                throw new IllegalArgumentException("Progress must be between 0 and 100");
            }
            
            goal.setProgress(newProgress);
            saveGoalsToFile();
            return true;
        } catch (Exception e) {
            System.out.println("Error updating progress: " + e.getMessage());
            return false;
        }
    }
    
    // Get all goals
    public ArrayList<Goal> getAllGoals() {
        return currentUser.getGoals();
    }
    
    // Get goal by name
    public Goal getGoal(String goalName) {
        return currentUser.findGoal(goalName);
    }
    
    // Delete a goal
    public boolean deleteGoal(String goalName) {
        try {
            boolean removed = currentUser.removeGoal(goalName);
            if (removed) {
                saveGoalsToFile();
                return true;
            }
            return false;
        } catch (Exception e) {
            System.out.println("Error deleting goal: " + e.getMessage());
            return false;
        }
    }
    
    // Get total goals count
    public int getTotalGoals() {
        return currentUser.getTotalGoals();
    }
    
    // Get completed goals count
    public int getCompletedGoals() {
        return currentUser.getCompletedGoals();
    }
    
    // Calculate average progress
    public double getAverageProgress() {
        ArrayList<Goal> goals = currentUser.getGoals();
        if (goals.isEmpty()) {
            return 0.0;
        }
        
        double totalProgress = 0.0;
        for (Goal goal : goals) {
            totalProgress += goal.getProgressPercentage();
        }
        return totalProgress / goals.size();
    }
    
    // Save goals to file
    private void saveGoalsToFile() {
        fileUtils.saveGoals(currentUser.getGoals());
    }
    
    // Load goals from file
    private void loadGoalsFromFile() {
        ArrayList<Goal> loadedGoals = fileUtils.loadGoals();
        for (Goal goal : loadedGoals) {
            currentUser.addGoal(goal);
        }
    }
}
