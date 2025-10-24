package model;

import java.util.ArrayList;

/**
 * User class represents a user with their goals
 * Demonstrates: Classes, Objects, Encapsulation, Collections
 */
public class User {
    // Private fields for encapsulation
    private String userName;
    private ArrayList<Goal> goals;
    
    // Constructor
    public User(String userName) {
        this.userName = userName;
        this.goals = new ArrayList<>();
    }
    
    // Getter methods
    public String getUserName() {
        return userName;
    }
    
    public ArrayList<Goal> getGoals() {
        return goals;
    }
    
    // Setter method
    public void setUserName(String userName) {
        this.userName = userName;
    }
    
    // Method to add a goal
    public void addGoal(Goal goal) {
        goals.add(goal);
    }
    
    // Method to remove a goal
    public boolean removeGoal(String goalName) {
        for (int i = 0; i < goals.size(); i++) {
            if (goals.get(i).getGoalName().equals(goalName)) {
                goals.remove(i);
                return true;
            }
        }
        return false;
    }
    
    // Method to find a goal by name
    public Goal findGoal(String goalName) {
        for (Goal goal : goals) {
            if (goal.getGoalName().equals(goalName)) {
                return goal;
            }
        }
        return null;
    }
    
    // Method to get total number of goals
    public int getTotalGoals() {
        return goals.size();
    }
    
    // Method to get completed goals count
    public int getCompletedGoals() {
        int count = 0;
        for (Goal goal : goals) {
            if (goal.isCompleted()) {
                count++;
            }
        }
        return count;
    }
}
