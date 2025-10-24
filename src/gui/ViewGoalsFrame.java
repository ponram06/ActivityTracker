package gui;

import model.Goal;
import services.GoalService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * ViewGoalsFrame displays all goals in a table format
 * Demonstrates: Swing Tables, Data Display, Custom Rendering
 */
public class ViewGoalsFrame extends JFrame implements ActionListener {
    private GoalService goalService;
    private JTable goalsTable;
    private DefaultTableModel tableModel;
    private JButton refreshButton;
    private JButton closeButton;
    private JLabel summaryLabel;
    
    public ViewGoalsFrame(GoalService goalService) {
        this.goalService = goalService;
        initializeGUI();
        loadGoalsData();
    }
    
    private void initializeGUI() {
        // Set frame properties
        setTitle("View All Goals");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(30, 144, 255));
        JLabel titleLabel = new JLabel("📋 Your Goals", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        titlePanel.add(titleLabel);
        
        // Table panel
        JPanel tablePanel = new JPanel();
        tablePanel.setLayout(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        tablePanel.setBackground(new Color(240, 248, 255));
        
        // Create table
        String[] columnNames = {"Goal Name", "Category", "Target", "Progress", "Progress %", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        
        goalsTable = new JTable(tableModel);
        goalsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        goalsTable.setRowHeight(25);
        goalsTable.setSelectionBackground(new Color(173, 216, 230));
        goalsTable.setGridColor(new Color(200, 200, 200));
        
        // Custom renderer for progress percentage column
        goalsTable.getColumnModel().getColumn(4).setCellRenderer(new ProgressRenderer());
        goalsTable.getColumnModel().getColumn(5).setCellRenderer(new StatusRenderer());
        
        // Set column widths
        goalsTable.getColumnModel().getColumn(0).setPreferredWidth(150); // Goal Name
        goalsTable.getColumnModel().getColumn(1).setPreferredWidth(100); // Category
        goalsTable.getColumnModel().getColumn(2).setPreferredWidth(80);  // Target
        goalsTable.getColumnModel().getColumn(3).setPreferredWidth(80);  // Progress
        goalsTable.getColumnModel().getColumn(4).setPreferredWidth(100); // Progress %
        goalsTable.getColumnModel().getColumn(5).setPreferredWidth(100); // Status
        
        JScrollPane scrollPane = new JScrollPane(goalsTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Goals List"));
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        // Summary panel
        JPanel summaryPanel = new JPanel();
        summaryPanel.setBackground(new Color(240, 248, 255));
        summaryLabel = new JLabel();
        summaryLabel.setFont(new Font("Arial", Font.BOLD, 12));
        summaryLabel.setForeground(new Color(70, 130, 180));
        summaryPanel.add(summaryLabel);
        tablePanel.add(summaryPanel, BorderLayout.SOUTH);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.setBackground(new Color(240, 248, 255));
        
        refreshButton = new JButton("🔄 Refresh");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 12));
        refreshButton.setBackground(new Color(30, 144, 255));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        refreshButton.addActionListener(this);
        
        closeButton = new JButton("❌ Close");
        closeButton.setFont(new Font("Arial", Font.BOLD, 12));
        closeButton.setBackground(new Color(220, 20, 60));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusPainted(false);
        closeButton.addActionListener(this);
        
        buttonPanel.add(refreshButton);
        buttonPanel.add(closeButton);
        
        // Add panels to main panel
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add main panel to frame
        add(mainPanel);
    }
    
    private void loadGoalsData() {
        // Clear existing data
        tableModel.setRowCount(0);
        
        // Get goals from service
        ArrayList<Goal> goals = goalService.getAllGoals();
        
        if (goals.isEmpty()) {
            // Show message when no goals exist
            Object[] emptyRow = {"No goals found", "", "", "", "", "Add some goals to get started!"};
            tableModel.addRow(emptyRow);
            summaryLabel.setText("📝 No goals yet. Start by adding your first goal!");
        } else {
            // Add goals to table
            for (Goal goal : goals) {
                Object[] row = {
                    goal.getGoalName(),
                    goal.getCategory(),
                    String.format("%.1f", goal.getTarget()),
                    String.format("%.1f", goal.getProgress()),
                    String.format("%.1f%%", goal.getProgressPercentage()),
                    goal.isCompleted() ? "Completed" : "In Progress"
                };
                tableModel.addRow(row);
            }
            
            // Update summary
            updateSummary(goals);
        }
    }
    
    private void updateSummary(ArrayList<Goal> goals) {
        int totalGoals = goals.size();
        int completedGoals = goalService.getCompletedGoals();
        double averageProgress = goalService.getAverageProgress();
        
        summaryLabel.setText(String.format(
            "📊 Summary: %d total goals | %d completed | %.1f%% average progress",
            totalGoals, completedGoals, averageProgress
        ));
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == refreshButton) {
            loadGoalsData();
            JOptionPane.showMessageDialog(this,
                "Goals data refreshed! 🔄",
                "Refreshed",
                JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == closeButton) {
            dispose();
        }
    }
    
    // Custom renderer for progress percentage
    private class ProgressRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            if (value != null && value.toString().contains("%")) {
                String percentStr = value.toString().replace("%", "");
                try {
                    double percent = Double.parseDouble(percentStr);
                    if (percent >= 100) {
                        c.setBackground(new Color(144, 238, 144)); // Light green
                    } else if (percent >= 70) {
                        c.setBackground(new Color(255, 255, 224)); // Light yellow
                    } else if (percent >= 30) {
                        c.setBackground(new Color(255, 228, 196)); // Light orange
                    } else {
                        c.setBackground(new Color(255, 182, 193)); // Light red
                    }
                } catch (NumberFormatException ex) {
                    c.setBackground(Color.WHITE);
                }
            } else {
                c.setBackground(Color.WHITE);
            }
            
            if (isSelected) {
                c.setBackground(table.getSelectionBackground());
            }
            
            return c;
        }
    }
    
    // Custom renderer for status
    private class StatusRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            if (value != null) {
                if (value.toString().equals("Completed")) {
                    c.setForeground(new Color(0, 128, 0)); // Green
                    setText("✅ " + value.toString());
                } else {
                    c.setForeground(new Color(255, 140, 0)); // Orange
                    setText("🔄 " + value.toString());
                }
            }
            
            if (isSelected) {
                c.setBackground(table.getSelectionBackground());
            } else {
                c.setBackground(Color.WHITE);
            }
            
            return c;
        }
    }
}
