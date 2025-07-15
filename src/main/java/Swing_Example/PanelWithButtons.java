package Swing_Example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PanelWithButtons extends JPanel {

    public PanelWithButtons() {
        setBounds(0, 0, 500, 500);
        setBackground(Color.LIGHT_GRAY);
        setLayout(null);

        JButton button = new JButton("שנה צבע");
        button.setBounds(150, 200, 200, 50);
        button.addActionListener((ActionEvent e) -> {
            setBackground(new Color(
                    (int) (Math.random() * 256),
                    (int) (Math.random() * 256),
                    (int) (Math.random() * 256)
            ));
            repaint();
        });

        add(button);
    }
}
