package services;

import model.Goal;
import utils.FileUtils;
import utils.MathUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * ReportGenerator creates reports about goal progress
 * Demonstrates: File Handling, Collections, Math Operations
 */
public class ReportGenerator implements ReportProvider {
    private FileUtils fileUtils;
    private MathUtils mathUtils;
    
    public ReportGenerator() {
        this.fileUtils = new FileUtils();
        this.mathUtils = new MathUtils();
    }
    
    // Generate basic progress report
    @Override
    public String generateProgressReport(ArrayList<Goal> goals) {
        if (goals.isEmpty()) {
            return "No goals to report on. Start by adding some goals!";
        }
        
        StringBuilder report = new StringBuilder();
        report.append("=== GOAL PROGRESS REPORT ===\n\n");
        
        // Basic statistics
        int totalGoals = goals.size();
        int completedGoals = 0;
        double totalProgress = 0.0;
        
        // Category breakdown
        Map<String, Integer> categoryCount = new HashMap<>();
        Map<String, Double> categoryProgress = new HashMap<>();
        
        for (Goal goal : goals) {
            double progressPercentage = goal.getProgressPercentage();
            totalProgress += progressPercentage;
            
            if (goal.isCompleted()) {
                completedGoals++;
            }
            
            // Category statistics
            String category = goal.getCategory();
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
            categoryProgress.put(category, categoryProgress.getOrDefault(category, 0.0) + progressPercentage);
        }
        
        double averageProgress = mathUtils.calculateAverage(totalProgress, totalGoals);
        
        // Overall statistics
        report.append("📊 OVERALL STATISTICS:\n");
        report.append("Total Goals: ").append(totalGoals).append("\n");
        report.append("Completed Goals: ").append(completedGoals).append("\n");
        report.append("In Progress: ").append(totalGoals - completedGoals).append("\n");
        report.append("Average Progress: ").append(String.format("%.1f", averageProgress)).append("%\n");
        report.append("Completion Rate: ").append(String.format("%.1f", (double)completedGoals/totalGoals*100)).append("%\n\n");
        
        // Category breakdown
        report.append("📋 CATEGORY BREAKDOWN:\n");
        for (Map.Entry<String, Integer> entry : categoryCount.entrySet()) {
            String category = entry.getKey();
            int count = entry.getValue();
            double avgCategoryProgress = categoryProgress.get(category) / count;
            report.append("- ").append(category).append(": ").append(count)
                  .append(" goals (Avg: ").append(String.format("%.1f", avgCategoryProgress)).append("%)\n");
        }
        report.append("\n");
        
        // Individual goal details
        report.append("🎯 INDIVIDUAL GOALS:\n");
        for (Goal goal : goals) {
            String status = goal.isCompleted() ? "✅ COMPLETED" : "🔄 IN PROGRESS";
            report.append("- ").append(goal.getGoalName())
                  .append(" (").append(goal.getCategory()).append("): ")
                  .append(String.format("%.1f", goal.getProgressPercentage())).append("% ")
                  .append(status).append("\n");
        }
        
        return report.toString();
    }
    
    // Generate detailed report and save to file
    public boolean generateAndSaveReport(ArrayList<Goal> goals) {
        try {
            String report = generateProgressReport(goals);
            return fileUtils.saveReport(report);
        } catch (Exception e) {
            System.out.println("Error generating report: " + e.getMessage());
            return false;
        }
    }
    
    // Generate summary statistics
    public String generateSummary(ArrayList<Goal> goals) {
        if (goals.isEmpty()) {
            return "No goals available for summary.";
        }
        
        int totalGoals = goals.size();
        int completedGoals = 0;
        double totalProgress = 0.0;
        
        for (Goal goal : goals) {
            if (goal.isCompleted()) {
                completedGoals++;
            }
            totalProgress += goal.getProgressPercentage();
        }
        
        double averageProgress = mathUtils.calculateAverage(totalProgress, totalGoals);
        
        return String.format("Summary: %d total goals, %d completed (%.1f%% completion rate), %.1f%% average progress",
                           totalGoals, completedGoals, (double)completedGoals/totalGoals*100, averageProgress);
    }
}

/**
 * Interface for report providers
 * Demonstrates: Interfaces
 */
interface ReportProvider {
    String generateProgressReport(ArrayList<Goal> goals);
}
