package utils;

import model.Goal;
import java.io.*;
import java.util.ArrayList;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * FileUtils handles file operations for saving and loading goals
 * Demonstrates: File Handling, Exception Handling
 */
public class FileUtils {
    private static final String GOALS_FILE = "goals.txt";
    private static final String REPORTS_FILE = "report.txt";
    
    // Save goals to file
    public boolean saveGoals(ArrayList<Goal> goals) {
        try (FileWriter writer = new FileWriter(GOALS_FILE)) {
            for (Goal goal : goals) {
                writer.write(goal.getGoalName() + "|" + 
                           goal.getCategory() + "|" + 
                           goal.getTarget() + "|" + 
                           goal.getProgress() + "\n");
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error saving goals: " + e.getMessage());
            return false;
        }
    }
    
    // Load goals from file
    public ArrayList<Goal> loadGoals() {
        ArrayList<Goal> goals = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(GOALS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 4) {
                    try {
                        String goalName = parts[0];
                        String category = parts[1];
                        double target = Double.parseDouble(parts[2]);
                        double progress = Double.parseDouble(parts[3]);
                        
                        Goal goal = new Goal(goalName, category, target);
                        goal.setProgress(progress);
                        goals.add(goal);
                    } catch (NumberFormatException e) {
                        System.out.println("Error parsing goal data: " + line);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Goals file not found. Starting with empty goal list.");
        } catch (IOException e) {
            System.out.println("Error loading goals: " + e.getMessage());
        }
        
        return goals;
    }
    
    // Save report to file
    public boolean saveReport(String report) {
        try (FileWriter writer = new FileWriter(REPORTS_FILE)) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String timestamp = dateFormat.format(new Date());
            
            writer.write("Goal Tracker Report\n");
            writer.write("Generated on: " + timestamp + "\n");
            writer.write("=" + "=".repeat(50) + "\n\n");
            writer.write(report);
            
            return true;
        } catch (IOException e) {
            System.out.println("Error saving report: " + e.getMessage());
            return false;
        }
    }
    
    // Check if goals file exists
    public boolean goalsFileExists() {
        File file = new File(GOALS_FILE);
        return file.exists();
    }
    
    // Get file size
    public long getGoalsFileSize() {
        File file = new File(GOALS_FILE);
        return file.exists() ? file.length() : 0;
    }
    
    // Backup goals file
    public boolean backupGoals() {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
            String timestamp = dateFormat.format(new Date());
            String backupFileName = "goals_backup_" + timestamp + ".txt";
            
            File originalFile = new File(GOALS_FILE);
            File backupFile = new File(backupFileName);
            
            if (!originalFile.exists()) {
                return false;
            }
            
            try (FileInputStream fis = new FileInputStream(originalFile);
                 FileOutputStream fos = new FileOutputStream(backupFile)) {
                
                byte[] buffer = new byte[1024];
                int length;
                while ((length = fis.read(buffer)) > 0) {
                    fos.write(buffer, 0, length);
                }
            }
            
            return true;
        } catch (IOException e) {
            System.out.println("Error creating backup: " + e.getMessage());
            return false;
        }
    }
}
