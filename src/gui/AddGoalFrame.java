package gui;

import services.GoalService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * AddGoalFrame allows users to add new goals
 * Demonstrates: Swing GUI, Input Validation, Event Handling
 */
public class AddGoalFrame extends JFrame implements ActionListener {
    private GoalService goalService;
    private MainMenuFrame parentFrame;
    
    // GUI Components
    private JTextField goalNameField;
    private JComboBox<String> categoryComboBox;
    private JTextField targetField;
    private JButton addButton;
    private JButton cancelButton;
    
    public AddGoalFrame(GoalService goalService, MainMenuFrame parentFrame) {
        this.goalService = goalService;
        this.parentFrame = parentFrame;
        
        initializeGUI();
    }
    
    private void initializeGUI() {
        // Set frame properties
        setTitle("Add New Goal");
        setSize(400, 300);
        setLocationRelativeTo(parentFrame);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(34, 139, 34));
        JLabel titleLabel = new JLabel("Add New Goal", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        titlePanel.add(titleLabel);
        
        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(new Color(240, 248, 255));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Goal Name
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Goal Name:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        goalNameField = new JTextField(20);
        goalNameField.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(goalNameField, gbc);
        
        // Category
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Category:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        String[] categories = {"Fitness", "Study", "Productivity", "Health", "Career", "Personal", "Other"};
        categoryComboBox = new JComboBox<>(categories);
        categoryComboBox.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(categoryComboBox, gbc);
        
        // Target
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Target Value:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        targetField = new JTextField(20);
        targetField.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(targetField, gbc);
        
        // Help label
        gbc.gridx = 1; gbc.gridy = 3;
        JLabel helpLabel = new JLabel("<html><i>Enter target value (e.g., 100 for 100%, 30 for 30 days, etc.)</i></html>");
        helpLabel.setFont(new Font("Arial", Font.ITALIC, 10));
        helpLabel.setForeground(new Color(105, 105, 105));
        formPanel.add(helpLabel, gbc);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.setBackground(new Color(240, 248, 255));
        
        addButton = new JButton("Add Goal");
        addButton.setFont(new Font("Arial", Font.BOLD, 12));
        addButton.setBackground(new Color(34, 139, 34));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.addActionListener(this);
        
        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Arial", Font.BOLD, 12));
        cancelButton.setBackground(new Color(220, 20, 60));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);
        cancelButton.addActionListener(this);
        
        buttonPanel.add(addButton);
        buttonPanel.add(cancelButton);
        
        // Add panels to main panel
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add main panel to frame
        add(mainPanel);
        
        // Set focus to goal name field
        goalNameField.requestFocus();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            addGoal();
        } else if (e.getSource() == cancelButton) {
            dispose();
        }
    }
    
    private void addGoal() {
        try {
            // Get input values
            String goalName = goalNameField.getText().trim();
            String category = (String) categoryComboBox.getSelectedItem();
            String targetText = targetField.getText().trim();
            
            // Validate inputs
            if (goalName.isEmpty()) {
                showError("Please enter a goal name.");
                goalNameField.requestFocus();
                return;
            }
            
            if (targetText.isEmpty()) {
                showError("Please enter a target value.");
                targetField.requestFocus();
                return;
            }
            
            double target;
            try {
                target = Double.parseDouble(targetText);
                if (target <= 0) {
                    showError("Target value must be greater than 0.");
                    targetField.requestFocus();
                    return;
                }
            } catch (NumberFormatException ex) {
                showError("Please enter a valid number for target value.");
                targetField.requestFocus();
                return;
            }
            
            // Add goal
            boolean success = goalService.addGoal(goalName, category, target);
            
            if (success) {
                JOptionPane.showMessageDialog(this,
                    "Goal '" + goalName + "' added successfully! 🎉",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                
                // Update parent frame status
                if (parentFrame != null) {
                    parentFrame.updateStatusLabel();
                }
                
                // Clear fields for next goal
                clearFields();
                
                // Ask if user wants to add another goal
                int choice = JOptionPane.showConfirmDialog(this,
                    "Would you like to add another goal?",
                    "Add Another Goal",
                    JOptionPane.YES_NO_OPTION);
                
                if (choice == JOptionPane.NO_OPTION) {
                    dispose();
                }
            } else {
                showError("Failed to add goal. Please try again.");
            }
            
        } catch (Exception ex) {
            showError("An error occurred: " + ex.getMessage());
        }
    }
    
    private void clearFields() {
        goalNameField.setText("");
        categoryComboBox.setSelectedIndex(0);
        targetField.setText("");
        goalNameField.requestFocus();
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(this,
            message,
            "Input Error",
            JOptionPane.ERROR_MESSAGE);
    }
}
