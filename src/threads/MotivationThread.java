package threads;

import services.FeedbackSystem;
import javax.swing.JOptionPane;

/**
 * MotivationThread runs in background to show motivational messages
 * Demonstrates: Threads, Background Processing
 */
public class MotivationThread extends Thread {
    private boolean running;
    private FeedbackSystem feedbackSystem;
    private static final int DELAY_SECONDS = 60; // Show message every 1 minute
    
    public MotivationThread() {
        this.running = false;
        this.feedbackSystem = new FeedbackSystem();
        this.setDaemon(true); // Make this a daemon thread
    }
    
    @Override
    public void run() {
        running = true;
        
        while (running) {
            try {
                // Wait for specified delay
                Thread.sleep(DELAY_SECONDS * 1000);
                
                if (running) {
                    // Show motivational message
                    showMotivationalMessage();
                }
            } catch (InterruptedException e) {
                System.out.println("Motivation thread interrupted: " + e.getMessage());
                break;
            }
        }
    }
    
    // Show motivational message using JOptionPane
    private void showMotivationalMessage() {
        try {
            String message = feedbackSystem.getGeneralMotivation();
            
            // Show message in a non-blocking way
            JOptionPane.showMessageDialog(
                null,
                message,
                "💪 Daily Motivation",
                JOptionPane.INFORMATION_MESSAGE
            );
        } catch (Exception e) {
            System.out.println("Error showing motivational message: " + e.getMessage());
        }
    }
    
    // Stop the motivation thread
    public void stopMotivation() {
        running = false;
        this.interrupt();
    }
    
    // Check if thread is running
    public boolean isRunning() {
        return running;
    }
    
    // Restart the motivation thread
    public void restartMotivation() {
        if (!running) {
            running = true;
            this.start();
        }
    }
}
