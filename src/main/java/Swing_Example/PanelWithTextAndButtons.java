package Swing_Example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PanelWithTextAndButtons extends JPanel {

    public PanelWithTextAndButtons() {
        setBounds(0, 0, 500, 500);
        setLayout(null);
        setBackground(Color.PINK);

        JLabel label = new JLabel("ברוך הבא!");
        label.setBounds(180, 100, 200, 30);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        add(label);

        JButton button = new JButton("שנה טקסט");
        button.setBounds(170, 200, 160, 50);
        button.addActionListener((ActionEvent e) -> label.setText("שינית אותי!"));

        add(button);
    }
}
