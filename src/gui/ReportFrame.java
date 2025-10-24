package gui;

import services.GoalService;
import services.ReportGenerator;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * ReportFrame displays and generates goal reports
 * Demonstrates: Swing GUI, File Operations, Report Generation
 */
public class ReportFrame extends JFrame implements ActionListener {
    private GoalService goalService;
    private ReportGenerator reportGenerator;
    
    // GUI Components
    private JTextArea reportArea;
    private JButton generateReportButton;
    private JButton saveReportButton;
    private JButton refreshButton;
    private JButton closeButton;
    private JLabel statusLabel;
    
    public ReportFrame(GoalService goalService, ReportGenerator reportGenerator) {
        this.goalService = goalService;
        this.reportGenerator = reportGenerator;
        
        initializeGUI();
        generateReport();
    }
    
    private void initializeGUI() {
        // Set frame properties
        setTitle("Goal Progress Report");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(220, 20, 60));
        JLabel titleLabel = new JLabel("📊 Goal Progress Report", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        titlePanel.add(titleLabel);
        
        // Report display panel
        JPanel reportPanel = new JPanel();
        reportPanel.setLayout(new BorderLayout());
        reportPanel.setBorder(BorderFactory.createTitledBorder("Report Details"));
        reportPanel.setBackground(new Color(240, 248, 255));
        
        reportArea = new JTextArea(20, 50);
        reportArea.setFont(new Font("Courier New", Font.PLAIN, 12));
        reportArea.setLineWrap(true);
        reportArea.setWrapStyleWord(true);
        reportArea.setEditable(false);
        reportArea.setBackground(new Color(255, 255, 255));
        reportArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(reportArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        reportPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.setBackground(new Color(240, 248, 255));
        
        generateReportButton = new JButton("🔄 Refresh Report");
        generateReportButton.setFont(new Font("Arial", Font.BOLD, 12));
        generateReportButton.setBackground(new Color(30, 144, 255));
        generateReportButton.setForeground(Color.WHITE);
        generateReportButton.setFocusPainted(false);
        generateReportButton.addActionListener(this);
        
        saveReportButton = new JButton("💾 Save to File");
        saveReportButton.setFont(new Font("Arial", Font.BOLD, 12));
        saveReportButton.setBackground(new Color(34, 139, 34));
        saveReportButton.setForeground(Color.WHITE);
        saveReportButton.setFocusPainted(false);
        saveReportButton.addActionListener(this);
        
        closeButton = new JButton("❌ Close");
        closeButton.setFont(new Font("Arial", Font.BOLD, 12));
        closeButton.setBackground(new Color(220, 20, 60));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusPainted(false);
        closeButton.addActionListener(this);
        
        buttonPanel.add(generateReportButton);
        buttonPanel.add(saveReportButton);
        buttonPanel.add(closeButton);
        
        // Status panel
        JPanel statusPanel = new JPanel();
        statusPanel.setBackground(new Color(240, 248, 255));
        statusLabel = new JLabel("Report generated successfully", JLabel.CENTER);
        statusLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        statusLabel.setForeground(new Color(105, 105, 105));
        statusPanel.add(statusLabel);
        
        // Add panels to main panel
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(reportPanel, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        bottomPanel.add(statusPanel, BorderLayout.SOUTH);
        bottomPanel.setBackground(new Color(240, 248, 255));
        
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        // Add main panel to frame
        add(mainPanel);
    }
    
    private void generateReport() {
        try {
            String report = reportGenerator.generateProgressReport(goalService.getAllGoals());
            
            // Add timestamp and header
            StringBuilder fullReport = new StringBuilder();
            fullReport.append("GOAL TRACKER - PROGRESS REPORT\n");
            fullReport.append("Generated on: ").append(new java.util.Date().toString()).append("\n");
            fullReport.append("=".repeat(60)).append("\n\n");
            fullReport.append(report);
            
            // Add summary at the end
            fullReport.append("\n").append("=".repeat(60)).append("\n");
            fullReport.append("QUICK SUMMARY:\n");
            fullReport.append(reportGenerator.generateSummary(goalService.getAllGoals()));
            fullReport.append("\n\n");
            fullReport.append("Thank you for using Goal Tracker! Keep pursuing your dreams! 🌟");
            
            reportArea.setText(fullReport.toString());
            reportArea.setCaretPosition(0); // Scroll to top
            
            statusLabel.setText("Report generated successfully at " + 
                              new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date()));
            
        } catch (Exception e) {
            reportArea.setText("Error generating report: " + e.getMessage());
            statusLabel.setText("Error generating report");
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == generateReportButton) {
            generateReport();
            JOptionPane.showMessageDialog(this,
                "Report refreshed successfully! 🔄",
                "Report Updated",
                JOptionPane.INFORMATION_MESSAGE);
                
        } else if (e.getSource() == saveReportButton) {
            saveReportToFile();
            
        } else if (e.getSource() == closeButton) {
            dispose();
        }
    }
    
    private void saveReportToFile() {
        try {
            boolean success = reportGenerator.generateAndSaveReport(goalService.getAllGoals());
            
            if (success) {
                JOptionPane.showMessageDialog(this,
                    "Report saved successfully to 'report.txt'! 💾\n\n" +
                    "You can find the file in the application directory.",
                    "Report Saved",
                    JOptionPane.INFORMATION_MESSAGE);
                    
                statusLabel.setText("Report saved to file at " + 
                                  new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date()));
            } else {
                JOptionPane.showMessageDialog(this,
                    "Failed to save report to file. Please check file permissions.",
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);
                    
                statusLabel.setText("Error saving report to file");
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "An error occurred while saving the report:\n" + ex.getMessage(),
                "Save Error",
                JOptionPane.ERROR_MESSAGE);
                
            statusLabel.setText("Error saving report: " + ex.getMessage());
        }
    }
}
