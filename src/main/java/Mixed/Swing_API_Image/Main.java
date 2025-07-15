package Mixed.Swing_API_Image;

import javax.swing.*;
import java.awt.image.BufferedImage;

public class Main {

    public static final int WIDTH = 500;
    public static final int HEIGHT = 500;

    public static void main(String[] args) {

        BufferedImage img = RequestManager.fetchImageFromJson();

        JFrame window = new JFrame("Swing Example");
        window.setSize(WIDTH, HEIGHT);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLocationRelativeTo(null);
        window.setResizable(false);
        window.setLayout(null);

        //הוספת פאנלים
        window.add(new MainPanel(img));

        window.setVisible(true);
    }
}
