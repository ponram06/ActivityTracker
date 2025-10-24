package model;

/**
 * Goal class represents a single goal with name, category, target and progress
 * Demonstrates: Classes, Objects, Encapsulation
 */
public class Goal {
    // Private fields for encapsulation
    private String goalName;
    private String category;
    private double target;
    private double progress;
    
    // Constructor
    public Goal(String goalName, String category, double target) {
        this.goalName = goalName;
        this.category = category;
        this.target = target;
        this.progress = 0.0; // Initially no progress
    }
    
    // Getter methods
    public String getGoalName() {
        return goalName;
    }
    
    public String getCategory() {
        return category;
    }
    
    public double getTarget() {
        return target;
    }
    
    public double getProgress() {
        return progress;
    }
    
    // Setter methods
    public void setGoalName(String goalName) {
        this.goalName = goalName;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public void setTarget(double target) {
        this.target = target;
    }
    
    public void setProgress(double progress) {
        if (progress >= 0 && progress <= 100) {
            this.progress = progress;
        }
    }
    
    // Method to calculate progress percentage
    public double getProgressPercentage() {
        return (progress / target) * 100;
    }
    
    // Method to check if goal is completed
    public boolean isCompleted() {
        return progress >= target;
    }
    
    // toString method for easy display
    @Override
    public String toString() {
        return goalName + " (" + category + ") - Progress: " + progress + "/" + target;
    }
}
