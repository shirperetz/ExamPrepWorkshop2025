package Swing_Example;

import javax.swing.*;
import java.awt.*;


public class SimpleSwingWindow {
    public static final int WIDTH = 500;
    public static final int HEIGHT = 500;

    public static void main(String[] args) {
        JFrame window = new JFrame("Swing Example");
        window.setSize(WIDTH, HEIGHT);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLocationRelativeTo(null);
        window.setResizable(false);
        window.setLayout(null);



        //הוספת פאנלים
//        window.add(new PanelWithButtons());
//        window.add(new PanelWithImage());
//        window.add(new PanelWithInput());
//        window.add(new PanelWithTextAndButtons());

        window.setVisible(true);
    }
}

