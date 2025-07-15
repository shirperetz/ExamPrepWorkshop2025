package Mixed.Swing_API_Image;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class MainPanel extends JPanel {
    private BufferedImage img;

    public MainPanel(BufferedImage img) {
        setBounds(0, 0, 500, 500);
        this.img = img;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (img != null) {
            g.drawImage(img, 0, 0, 500, 500, null);
        }
    }

}
