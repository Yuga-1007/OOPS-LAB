package com.studyopedia;

import javax.swing.*;
import java.awt.*;

public class YUGA1 extends JFrame {
    private JTextField txtInput;
    private JLabel lblResult;

    public YUGA1() {
        setTitle("Temperature Converter");
        setSize(400, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));

        JLabel lblPrompt = new JLabel("Temperature: ");
        txtInput = new JTextField(15);
        JButton btnToFahrenheit = new JButton("C to F");
        JButton btnToCelsius = new JButton("F to C");
        JButton btnClear = new JButton("Clear");
        lblResult = new JLabel("Result: ");
        lblResult.setFont(new Font("Arial", Font.BOLD, 13));

        JLabel lblStudentInfo = new JLabel("Name: YUGASHREE R | Reg No: 2117250020530");
        lblStudentInfo.setFont(new Font("Arial", Font.ITALIC, 12));
        lblStudentInfo.setForeground(Color.BLUE);

        btnToFahrenheit.addActionListener(e -> {
            String text = txtInput.getText();
            if (text == null || text.trim().isEmpty()) {
                lblResult.setText("Please enter a temperature value.");
                return;
            }
            try {
                double c = Double.parseDouble(text.trim());
                double f = (c * 9.0 / 5.0) + 32.0;
                if (f == (long) f) {
                    lblResult.setText(String.format("Result: %.1f °F", f));
                } else {
                    lblResult.setText(String.format("Result: %.2f °F", f));
                }
            } catch (NumberFormatException ex) {
                lblResult.setText("Invalid input! Please enter a numeric value.");
            }
        });

        btnToCelsius.addActionListener(e -> {
            String text = txtInput.getText();
            if (text == null || text.trim().isEmpty()) {
                lblResult.setText("Please enter a temperature value.");
                return;
            }
            try {
                double f = Double.parseDouble(text.trim());
                double c = (f - 32.0) * 5.0 / 9.0;
                if (c == (long) c) {
                    lblResult.setText(String.format("Result: %.1f °C", c));
                } else {
                    lblResult.setText(String.format("Result: %.2f °C", c));
                }
            } catch (NumberFormatException ex) {
                lblResult.setText("Invalid input! Please enter a numeric value.");
            }
        });

        btnClear.addActionListener(e -> {
            txtInput.setText("");
            lblResult.setText("Result: ");
        });

        add(lblPrompt);
        add(txtInput);
        add(btnToFahrenheit);
        add(btnToCelsius);
        add(btnClear);
        add(lblResult);
        add(lblStudentInfo);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(YUGA1::new);
    }
}
