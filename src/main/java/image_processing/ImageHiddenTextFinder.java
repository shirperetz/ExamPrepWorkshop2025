package image_processing;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

public class ImageHiddenTextFinder {

}

class QRNumberReveal1 {
    public static void main(String[] args) {
        run("src/main/resources/Image_from_ws_2024_a_helper.png");
    }

    public static void run(String path) {
        try {
            BufferedImage image = ImageIO.read(new File(path));

            // שלב 1: הבהרה חזקה
            int amount = 100;
            for (int x = 0; x < image.getWidth(); x++) {
                for (int y = 0; y < image.getHeight(); y++) {
                    Color c = new Color(image.getRGB(x, y));
                    int r = clamp(c.getRed() + amount);
                    int g = clamp(c.getGreen() + amount);
                    int b = clamp(c.getBlue() + amount);
                    image.setRGB(x, y, new Color(r, g, b).getRGB());
                }
            }

            // שלב 2: גילוי קצוות
            BufferedImage result = new BufferedImage(image.getWidth(), image.getHeight(), image.getType());
            int threshold = 20;

            for (int x = 0; x < image.getWidth() - 1; x++) {
                for (int y = 0; y < image.getHeight() - 1; y++) {
                    Color current = new Color(image.getRGB(x, y));
                    Color right = new Color(image.getRGB(x + 1, y));
                    Color down = new Color(image.getRGB(x, y + 1));

                    int diff = colorDiff(current, right) + colorDiff(current, down);

                    if (diff > threshold) {
                        result.setRGB(x, y, Color.BLACK.getRGB());
                    } else {
                        result.setRGB(x, y, Color.WHITE.getRGB());
                    }
                }
            }

            ImageIO.write(result, "png", new File("output_qr_reveal.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static int clamp(int value) {
        if (value < 0) return 0;
        if (value > 255) return 255;
        return value;
    }

    private static int colorDiff(Color c1, Color c2) {
        int r = Math.abs(c1.getRed() - c2.getRed());
        int g = Math.abs(c1.getGreen() - c2.getGreen());
        int b = Math.abs(c1.getBlue() - c2.getBlue());
        return (r + g + b) / 3;
    }
}




/**
 * מסיר את הצבעים הכי נפוצים בתמונה כדי לחשוף מידע נסתר.<br><br>
 *
 * לפעמים מספרים או טקסט מוסתרים נכתבים בצבעים חריגים,<br>
 * ואילו הרקע או הרעש מופיעים בצבעים שחוזרים על עצמם המון.<br><br>
 *
 * איך זה עובד?<br>
 * - סופרים את כל הפיקסלים בתמונה לפי RGB<br>
 * - ממיינים מהכי נפוץ להכי נדיר<br>
 * - מחליפים את N הצבעים הכי נפוצים בלבן<br>
 * - שומרים את התמונה בשם חדש: output_removed_common.jpg<br>
 */
class RemoveCommonColors1 {
    public static void main(String[] args) {
        run("src/main/resources/Hidden_Number_Image.jpg", 1000);  // 10 זה מספר הצבעים להסרה
    }

    public static void run(String path, int topColorsToRemove) {
        try {
            BufferedImage image = ImageIO.read(new File(path));
            Map<Integer, Integer> colorCount = new HashMap<>();

            // שלב 1: סופרים כל צבע
            for (int x = 0; x < image.getWidth(); x++) {
                for (int y = 0; y < image.getHeight(); y++) {
                    int rgb = image.getRGB(x, y);
                    colorCount.put(rgb, colorCount.getOrDefault(rgb, 0) + 1);
                }
            }

            // שלב 2: מזהים את הצבעים הכי נפוצים
            List<Integer> sortedColors = colorCount.entrySet().stream()
                    .sorted((a, b) -> b.getValue() - a.getValue())
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());

            Set<Integer> toRemove = new HashSet<>(sortedColors.subList(0, Math.min(topColorsToRemove, sortedColors.size())));

            // שלב 3: מסירים את הצבעים האלה מהתמונה
            for (int x = 0; x < image.getWidth(); x++) {
                for (int y = 0; y < image.getHeight(); y++) {
                    int rgb = image.getRGB(x, y);
                    if (toRemove.contains(rgb)) {
                        image.setRGB(x, y, Color.WHITE.getRGB());
                    }
                }
            }

            ImageIO.write(image, "png", new File("output_removed_common.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}