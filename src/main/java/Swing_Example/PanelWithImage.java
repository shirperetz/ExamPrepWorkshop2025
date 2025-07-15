package Swing_Example;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class PanelWithImage extends JPanel {
    private BufferedImage img;

    public PanelWithImage() {
        setBounds(0, 0, 500, 500);
        try {
            img = ImageIO.read(new File("src/main/resources/input.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (img != null) {
            g.drawImage(img, 50, 50, 400, 400, null);
        }
    }
}
