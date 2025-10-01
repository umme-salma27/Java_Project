import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleTemperatureConverter {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Temperature Converter");
        frame.setSize(350, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); // using absolute layout
        frame.setLocationRelativeTo(null); // Center the frame on the screen

        // Labels and Input
        JLabel title = new JLabel("Temperature Converter");
        title.setBounds(70, 10, 200, 25);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setForeground(Color.BLUE);

        JLabel inputLabel = new JLabel("Enter Temperature:");
        inputLabel.setBounds(30, 50, 120, 25);

        JTextField inputField = new JTextField();
        inputField.setBounds(160, 50, 130, 25);

        JLabel fromLabel = new JLabel("From:");
        fromLabel.setBounds(30, 85, 50, 25);

        JComboBox<String> fromBox = new JComboBox<>(new String[] { "Celsius", "Fahrenheit", "Kelvin" });
        fromBox.setBounds(80, 85, 90, 25);

        JLabel toLabel = new JLabel("To:");
        toLabel.setBounds(180, 85, 30, 25);

        JComboBox<String> toBox = new JComboBox<>(new String[] { "Celsius", "Fahrenheit", "Kelvin" });
        toBox.setBounds(210, 85, 90, 25);

        JButton convertButton = new JButton("Convert");
        convertButton.setBounds(110, 120, 100, 30);
        convertButton.setBackground(Color.GREEN);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(30, 160, 280, 25);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));

        // Add components to frame
        frame.add(title);
        frame.add(inputLabel);
        frame.add(inputField);
        frame.add(fromLabel);
        frame.add(fromBox);
        frame.add(toLabel);
        frame.add(toBox);
        frame.add(convertButton);
        frame.add(resultLabel);

        // Action on button click
        convertButton.addActionListener(e-> {
             
                try {
                    double inputTemp = Double.parseDouble(inputField.getText());
                    String from = (String) fromBox.getSelectedItem();
                    String to = (String) toBox.getSelectedItem();
                    double x;

                    // Convert from selected unit to Celsius
                    if (from.equals("Celsius")) {
                        x = inputTemp;
                    } else if (from.equals("Fahrenheit")) {
                        x = (inputTemp - 32) * 5 / 9;
                    } else {
                        x = inputTemp - 273.15;
                    }

                    // Convert Celsius to target unit
                    double result;
                    if (to.equals("Celsius")) {
                        result = x;
                    } else if (to.equals("Fahrenheit")) {
                        result = (x * 9 / 5) + 32;
                    } else {
                        result = x + 273.15;
                    }

                    resultLabel.setText("Result: " + String.format("%.2f", result) + " " + to);
                } catch (Exception ex) {
                    resultLabel.setText("Please enter a valid number.");
                }
            
        });

        frame.setVisible(true);
    }
}
