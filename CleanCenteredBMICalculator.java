import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CleanCenteredBMICalculator {
    public static void main(String[] args) {
        JFrame frame = new JFrame("BMI Calculator");
        frame.setSize(380, 230);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));
        frame.setLocationRelativeTo(null); // Center the frame on the screen

        // Title Panel
        JLabel title = new JLabel("BMI - Calculator");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setForeground(Color.red);
        title.setHorizontalAlignment(SwingConstants.CENTER); // Center text in the panel

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.add(title, BorderLayout.CENTER);

        // Input Panel using FlowLayout for center alignment
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));

        JLabel weightLabel = new JLabel("Weight (kg):");
        JTextField weightField = new JTextField(8);
        JLabel heightLabel = new JLabel("Height (m):");
        JTextField heightField = new JTextField(8);

        inputPanel.add(weightLabel);
        inputPanel.add(weightField);
        inputPanel.add(heightLabel);
        inputPanel.add(heightField);

        // Bottom Panel for button and results
        JPanel bottomPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        JButton calcButton = new JButton("Calculate BMI");
        JLabel resultLabel = new JLabel("Your BMI is: ", SwingConstants.CENTER);
        JLabel categoryLabel = new JLabel("Category: ", SwingConstants.CENTER);

        calcButton.setBackground(Color.GREEN);
        calcButton.setForeground(Color.BLACK);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));
        categoryLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        bottomPanel.add(calcButton);
        bottomPanel.add(resultLabel);
        bottomPanel.add(categoryLabel);

        // Add components to frame
        frame.add(titlePanel, BorderLayout.NORTH);
        frame.add(inputPanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        // BMI calculation logic
        calcButton.addActionListener(e -> {
            try {
                double weight = Double.parseDouble(weightField.getText());
                double height = Double.parseDouble(heightField.getText());
                double bmi = weight / (height * height);
                resultLabel.setText("Your BMI is: " + String.format("%.2f", bmi));

                String category = (bmi < 18.5) ? "Underweight"
                        : (bmi < 24.9) ? "Normal" : (bmi < 29.9) ? "Overweight" : "Obese";
                categoryLabel.setText("Category: " + category);
            } catch (Exception ex) {
                resultLabel.setText("Enter valid numbers!");
                categoryLabel.setText("");
            }
        });

        frame.setVisible(true);
    }
}
