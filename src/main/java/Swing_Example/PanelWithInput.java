package Swing_Example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PanelWithInput extends JPanel {

    public PanelWithInput() {
        setBounds(0, 0, 500, 500);
        setLayout(null);
        setBackground(Color.CYAN);

        JTextField input = new JTextField();
        input.setBounds(130, 150, 240, 30);
        add(input);

        JButton button = new JButton("הדפס לקונסול");
        button.setBounds(170, 200, 160, 40);
        button.addActionListener((ActionEvent e) -> {
            String text = input.getText();
            System.out.println("המשתמש הקליד: " + text);
        });

        add(button);
    }
}
