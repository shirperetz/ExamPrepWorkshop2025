package image_processing;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

public class ImageUtilsMain {
    public static void main(String[] args) {
        String imagePath = "src/main/resources/input.jpg"; // שים פה את הנתיב של התמונה שלך
    }

}

/**
 * מחשיך תמונה – איך זה עובד?
 *
 * כל פיקסל בתמונה בנוי מ־3 ערוצים: אדום (Red), ירוק (Green), וכחול (Blue),
 * הערכים שלהם נעים מ-0 עד 255.
 *
 * בפונקציה הזו:
 * - עוברים על כל פיקסל
 * - מכפילים כל ערוץ ב־0.5 (ככה הוא נהיה כהה יותר)
 * - מבטיחים שהתוצאה לא תעבור את 255 ולא תרד מתחת ל-0 (clamp)
 * - שומרים את התמונה בשם חדש: output_darken.jpg
 */
class DarkenImage {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }
    public static void run(String path) {
        double amount = 0.3; // שינוי החשכה – אפשר להחליף מספר כאן בלבד
        try {
            File input = new File(path);
            BufferedImage img = ImageIO.read(input);

            for (int x = 0; x < img.getWidth(); x++) {
                for (int y = 0; y < img.getHeight(); y++) {
                    Color c = new Color(img.getRGB(x, y));

                    int r = clamp((int) (c.getRed() * amount));
                    int g = clamp((int) (c.getGreen() * amount));
                    int b = clamp((int) (c.getBlue() * amount));

                    img.setRGB(x, y, new Color(r, g, b).getRGB());
                }
            }

            ImageIO.write(img, "jpg", new File("output_darken.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * מבטיח שערך צבע לא יחרוג מהתחום החוקי:  0–255
     */
    private static int clamp(int value) {
        if (value < 0) return 0;
        if (value > 255) return 255;
        return value;
    }
}



/**
 * מבהיר תמונה – איך זה עובד?
 *
 * כל ערוץ צבע מקבל תוספת של "amount" – מספר שנקבע למעלה
 * לדוגמה: אם amount = 50, כל ערוץ (R, G, B) יוגדל ב־50
 *
 * שים לב:
 * - אפשר לשלוט על רמת ההבהרה על ידי שינוי הערך בשורה אחת בלבד
 * - משתמשים ב־clamp כדי לא לעבור את 255
 * - שומרים לקובץ בשם: output_brighten.jpg
 */
class BrightenImage {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }
    public static void run(String path) {
        int amount = 80;

        try {
            File input = new File(path);
            BufferedImage img = ImageIO.read(input);

            for (int x = 0; x < img.getWidth(); x++) {
                for (int y = 0; y < img.getHeight(); y++) {
                    Color c = new Color(img.getRGB(x, y));

                    int r = clamp(c.getRed() + amount);
                    int g = clamp(c.getGreen() + amount);
                    int b = clamp(c.getBlue() + amount);

                    img.setRGB(x, y, new Color(r, g, b).getRGB());
                }
            }

            ImageIO.write(img, "jpg", new File("output_brighten.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * מבטיח שערך צבע לא יחרוג מהתחום החוקי 0–255
     */
    private static int clamp(int value) {
        if (value < 0) return 0;
        if (value > 255) return 255;
        return value;
    }
}



/**
 * ממיר לגווני אפור – איך זה עובד?
 *
 * לכל פיקסל מחשבים ממוצע של שלושת הערוצים (R + G + B) / 3
 * ואז שמים את אותו ערך בדיוק בכל הערוצים, ככה שהתמונה נראית בשחור-לבן
 *
 * אין צורך ב־clamp פה, כי ממוצע של ערכים בתחום 0–255 יישאר בתחום.
 */
class GrayscaleImage {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }
    public static void run(String path) {
        try {
            File input = new File(path);
            BufferedImage img = ImageIO.read(input);

            for (int x = 0; x < img.getWidth(); x++) {
                for (int y = 0; y < img.getHeight(); y++) {
                    Color c = new Color(img.getRGB(x, y));

                    int avg = (c.getRed() + c.getGreen() + c.getBlue()) / 3;

                    img.setRGB(x, y, new Color(avg, avg, avg).getRGB());
                }
            }

            ImageIO.write(img, "jpg", new File("output_grayscale.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



/**
 * הופך צבעים – מה הכוונה?
 *
 * כל ערך של צבע נהפך ל־(255 - ערך) – כלומר "הנגטיב" שלו.
 * לדוגמה:
 * - לבן (255,255,255) הופך לשחור (0,0,0)
 * - כחול כהה (0,0,50) הופך לצהוב בהיר (255,255,205)
 *
 * בסוף שומרים את התמונה בשם: output_invert.jpg
 */
class InvertColors {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }
    public static void run(String path) {
        try {
            File input = new File(path);
            BufferedImage img = ImageIO.read(input);

            for (int x = 0; x < img.getWidth(); x++) {
                for (int y = 0; y < img.getHeight(); y++) {
                    Color c = new Color(img.getRGB(x, y));

                    int r = 255 - c.getRed();
                    int g = 255 - c.getGreen();
                    int b = 255 - c.getBlue();

                    img.setRGB(x, y, new Color(r, g, b).getRGB());
                }
            }

            ImageIO.write(img, "jpg", new File("output_invert.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



/**
 * מטשטש תמונה
 *
 * איך זה עובד?
 * לכל פיקסל, מחליפים את הצבע שלו בממוצע של הפיקסלים שסביבו (9 פיקסלים כולל עצמו)
 * התוצאה היא טשטוש – קווים חדים נמרחים, פרטים קטנים נעלמים
 *
 * מתאים להחלקת תמונה או הכנתה לגילוי קצוות
 */
class BlurImage {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        try {
            BufferedImage original = ImageIO.read(new File(path));
            BufferedImage result = new BufferedImage(original.getWidth(), original.getHeight(), original.getType());

            for (int x = 1; x < original.getWidth() - 1; x++) {
                for (int y = 1; y < original.getHeight() - 1; y++) {
                    int sumRed = 0, sumGreen = 0, sumBlue = 0;

                    for (int dx = -1; dx <= 1; dx++) {
                        for (int dy = -1; dy <= 1; dy++) {
                            Color c = new Color(original.getRGB(x + dx, y + dy));
                            sumRed += c.getRed();
                            sumGreen += c.getGreen();
                            sumBlue += c.getBlue();
                        }
                    }

                    int avgRed = sumRed / 9;
                    int avgGreen = sumGreen / 9;
                    int avgBlue = sumBlue / 9;

                    result.setRGB(x, y, new Color(avgRed, avgGreen, avgBlue).getRGB());
                }
            }

            ImageIO.write(result, "jpg", new File("output_blur.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



/**
 * מחדד תמונה
 *
 * איך זה עובד?
 * הפיקסל המרכזי מוכפל ב־5
 * ומפחיתים ממנו את השכנים למעלה, למטה, ימין ושמאל (כל אחד פעם אחת)
 * שיטה קלאסית שמדגישה גבולות בצורה יציבה
 */
class SharpenImage {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        try {
            BufferedImage original = ImageIO.read(new File(path));
            BufferedImage result = new BufferedImage(original.getWidth(), original.getHeight(), original.getType());

            for (int x = 1; x < original.getWidth() - 1; x++) {
                for (int y = 1; y < original.getHeight() - 1; y++) {
                    Color center = new Color(original.getRGB(x, y));
                    Color top = new Color(original.getRGB(x, y - 1));
                    Color bottom = new Color(original.getRGB(x, y + 1));
                    Color left = new Color(original.getRGB(x - 1, y));
                    Color right = new Color(original.getRGB(x + 1, y));

                    int r = center.getRed() * 5 - top.getRed() - bottom.getRed() - left.getRed() - right.getRed();
                    int g = center.getGreen() * 5 - top.getGreen() - bottom.getGreen() - left.getGreen() - right.getGreen();
                    int b = center.getBlue() * 5 - top.getBlue() - bottom.getBlue() - left.getBlue() - right.getBlue();

                    r = clamp(r);
                    g = clamp(g);
                    b = clamp(b);

                    result.setRGB(x, y, new Color(r, g, b).getRGB());
                }
            }

            ImageIO.write(result, "jpg", new File("output_sharpen.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static int clamp(int val) {
        if (val < 0) return 0;
        if (val > 255) return 255;
        return val;
    }
}




/**
 * מגלה קצוות בתמונה
 *
 * איך זה עובד?
 * מחשבים את ההפרש בצבע בין כל פיקסל לבין הפיקסל שמימינו ולמטה ממנו
 * אם ההבדל גדול – מדובר בקצה, אז צובעים שחור
 * אם ההבדל קטן – צובעים לבן
 */
class EdgeDetection {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        try {
            BufferedImage image = ImageIO.read(new File(path));
            BufferedImage result = new BufferedImage(image.getWidth(), image.getHeight(), image.getType());

            int threshold = 30;

            for (int x = 0; x < image.getWidth() - 1; x++) {
                for (int y = 0; y < image.getHeight() - 1; y++) {
                    Color current = new Color(image.getRGB(x, y));
                    Color right = new Color(image.getRGB(x + 1, y));
                    Color down = new Color(image.getRGB(x, y + 1));

                    int diffRight = colorDiff(current, right);
                    int diffDown = colorDiff(current, down);

                    if (diffRight > threshold || diffDown > threshold) {
                        result.setRGB(x, y, Color.BLACK.getRGB());
                    } else {
                        result.setRGB(x, y, Color.WHITE.getRGB());
                    }
                }
            }

            ImageIO.write(result, "jpg", new File("output_edges.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static int colorDiff(Color c1, Color c2) {
        int r = Math.abs(c1.getRed() - c2.getRed());
        int g = Math.abs(c1.getGreen() - c2.getGreen());
        int b = Math.abs(c1.getBlue() - c2.getBlue());
        return (r + g + b) / 3;
    }
}



/**
 * מחדד ומנקה רעש בתמונה כדי לחשוף מספרים/קווים דקים
 *
 * איך זה עובד?
 * - מבהירים את התמונה בצורה חזקה
 * - אחר כך מבצעים גילוי קצוות
 * - מתאים לשאלות שבהן מסתירים מספר או QR בתוך תמונה
 */
class QRNumberReveal {
    public static void main(String[] args) {
        run("src/main/resources/Hidden_Number_Image.jpg");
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

            ImageIO.write(result, "jpg", new File("output_qr_reveal.jpg"));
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
class RemoveCommonColors {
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

            ImageIO.write(image, "jpg", new File("output_removed_common.jpg"));
            System.out.println("✅ סיום – נשמר כ: output_removed_common.jpg");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



/**
 * הגברת ניגודיות – איך זה עובד?
 *
 * פעולה זו מותחת את טווח הצבעים כך שהבהירים יהיו בהירים יותר
 * והכהים כהים יותר, לפי נוסחת מתיחה סטנדרטית.
 *
 * הערה: ניגודיות גבוהה מדי עלולה לגרום לאיבוד פרטים.
 */
class ContrastStretching {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        double factor = 2; // שליטה בניגודיות – ערך גדול מ־1 = יותר ניגודיות
        try {
            BufferedImage img = ImageIO.read(new File(path));
            for (int x = 0; x < img.getWidth(); x++) {
                for (int y = 0; y < img.getHeight(); y++) {
                    Color c = new Color(img.getRGB(x, y));
                    int r = clamp((int)((c.getRed() - 128) * factor + 128));
                    int g = clamp((int)((c.getGreen() - 128) * factor + 128));
                    int b = clamp((int)((c.getBlue() - 128) * factor + 128));
                    img.setRGB(x, y, new Color(r, g, b).getRGB());
                }
            }
            ImageIO.write(img, "jpg", new File("output_contrast.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static int clamp(int v) {
        return Math.max(0, Math.min(255, v));
    }
}



/**
 * הפיכה לשחור־לבן – איך זה עובד?
 *
 * פעולה זו הופכת כל פיקסל ללבן או שחור בלבד לפי סף קבוע (threshold).
 * לדוגמה: אם הממוצע של R+G+B קטן מ־128 – הפיקסל יהפוך לשחור, אחרת ללבן.
 */
class ThresholdBlackWhite {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        int threshold = 128;
        try {
            BufferedImage img = ImageIO.read(new File(path));
            for (int x = 0; x < img.getWidth(); x++) {
                for (int y = 0; y < img.getHeight(); y++) {
                    Color c = new Color(img.getRGB(x, y));
                    int avg = (c.getRed() + c.getGreen() + c.getBlue()) / 3;
                    Color bw = (avg < threshold) ? Color.BLACK : Color.WHITE;
                    img.setRGB(x, y, bw.getRGB());
                }
            }
            ImageIO.write(img, "jpg", new File("output_threshold.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



/**
 * חיפוש צבע – מה זה עושה?
 *
 * פעולה זו מחפשת צבע מסוים לפי ערכי R, G, B.
 * כל פיקסל שהתאים – נשאר, כל השאר הופכים ללבן.
 */
class FilterByColor {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        Color target = new Color(53, 25, 25); // לדוגמה – רק פיקסלים אדומים
        int tolerance = 50; // טווח סטייה מותר

        try {
            BufferedImage img = ImageIO.read(new File(path));
            for (int x = 0; x < img.getWidth(); x++) {
                for (int y = 0; y < img.getHeight(); y++) {
                    Color c = new Color(img.getRGB(x, y));
                    if (colorDistance(c, target) < tolerance) {
                        img.setRGB(x, y, c.getRGB());
                    } else {
                        img.setRGB(x, y, Color.WHITE.getRGB());
                    }
                }
            }
            ImageIO.write(img, "jpg", new File("output_filter_color.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static int colorDistance(Color c1, Color c2) {
        int dr = c1.getRed() - c2.getRed();
        int dg = c1.getGreen() - c2.getGreen();
        int db = c1.getBlue() - c2.getBlue();
        return (int)Math.sqrt(dr * dr + dg * dg + db * db);
    }
}



/**
 * סימון צבעים נדירים – איך זה עובד?
 *
 * הפעולה סופרת את כל הצבעים בתמונה, ואז שומרת רק צבעים שהופיעו פחות מ־5 פעמים.
 * הצבעים הנדירים נשמרים – כל השאר נצבעים בלבן.
 */
class RareColorHighlighter {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        try {
            BufferedImage img = ImageIO.read(new File(path));
            Map<Integer, Integer> colorCount = new HashMap<>();

            for (int x = 0; x < img.getWidth(); x++) {
                for (int y = 0; y < img.getHeight(); y++) {
                    int rgb = img.getRGB(x, y);
                    colorCount.put(rgb, colorCount.getOrDefault(rgb, 0) + 1);
                }
            }

            int rarityThreshold = 5;

            for (int x = 0; x < img.getWidth(); x++) {
                for (int y = 0; y < img.getHeight(); y++) {
                    int rgb = img.getRGB(x, y);
                    if (colorCount.get(rgb) < rarityThreshold) {
                        img.setRGB(x, y, rgb);
                    } else {
                        img.setRGB(x, y, Color.WHITE.getRGB());
                    }
                }
            }

            ImageIO.write(img, "jpg", new File("output_rare_colors.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



/**
 * החלפת צבע – איך זה עובד?
 *
 * בכל פעם שמזהים פיקסל בצבע מסוים (target), מחליפים אותו בצבע אחר (replacement).
 * לדוגמה: אם target הוא אדום (255,0,0), כל אדום יוחלף בצהוב (255,255,0).
 *
 * שים לב:
 * - צריך לוודא שהשוואת הצבעים לוקחת בחשבון גם גוונים קרובים (אם רוצים).
 * - פה נשתמש בהשוואה מדויקת בלבד (ללא טולרנס).
 * - שומרים לקובץ בשם: output_replace_color.jpg
 */
class ReplaceColor {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        Color target = new Color(132, 51, 47);
        Color replacement = new Color(255, 255, 0);

        try {
            BufferedImage img = ImageIO.read(new File(path));

            for (int x = 0; x < img.getWidth(); x++) {
                for (int y = 0; y < img.getHeight(); y++) {
                    Color current = new Color(img.getRGB(x, y));
                    if (current.equals(target)) {
                        img.setRGB(x, y, replacement.getRGB());
                    }
                }
            }

            ImageIO.write(img, "jpg", new File("output_replace_color.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



/**
 * שיקוף תמונה – מה הכוונה?
 *
 * שיקוף אופקי (flip horizontal):
 * - מציבים את כל הפיקסלים מהצד הימני לצד השמאלי (וההפך).
 * - מתקבל אפקט "מראה".
 *
 * שומרים לקובץ בשם: output_flip_horizontal.jpg
 */
class FlipHorizontal {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        try {
            BufferedImage img = ImageIO.read(new File(path));
            int width = img.getWidth();
            int height = img.getHeight();

            BufferedImage flipped = new BufferedImage(width, height, img.getType());

            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    int rgb = img.getRGB(x, y);
                    flipped.setRGB(width - x - 1, y, rgb);
                }
            }

            ImageIO.write(flipped, "jpg", new File("output_flip_horizontal.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


/**
 * סיבוב תמונה ב־90 מעלות ימינה – איך זה עובד?
 *
 * - הופכים את כל הפיקסלים כך שהשורות הופכות לעמודות.
 * - הפיקסל שהיה ב־(x,y) יופיע במקום (y, width-1-x).
 *
 * שומרים לקובץ בשם: output_rotate_90.jpg
 */
class Rotate90 {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        try {
            BufferedImage img = ImageIO.read(new File(path));
            int width = img.getWidth();
            int height = img.getHeight();

            BufferedImage rotated = new BufferedImage(height, width, img.getType());

            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    rotated.setRGB(y, width - 1 - x, img.getRGB(x, y));
                }
            }

            ImageIO.write(rotated, "jpg", new File("output_rotate_90.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


/**
 * מחשב סטטיסטיקות על התמונה
 *
 * מה הקוד עושה?
 * - סופר את מספר הפיקסלים
 * - מחשב ממוצע לכל ערוץ צבע (R, G, B)
 * - מחשב את ערך הפיקסל הכי כהה (סכום ערוצי RGB הנמוך ביותר)
 * - מחשב את ערך הפיקסל הכי בהיר (סכום ערוצי RGB הגבוה ביותר)
 */
class HighestAndLowestPixelRank {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        try {
            File input = new File(path);
            BufferedImage img = ImageIO.read(input);

            long totalR = 0, totalG = 0, totalB = 0;
            int darkestSum = 255 * 3;
            int brightestSum = 0;
            Color darkestColor = null;
            Color brightestColor = null;
            int width = img.getWidth();
            int height = img.getHeight();
            int pixelCount = width * height;

            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    Color c = new Color(img.getRGB(x, y));
                    int r = c.getRed();
                    int g = c.getGreen();
                    int b = c.getBlue();
                    int sum = r + g + b;

                    totalR += r;
                    totalG += g;
                    totalB += b;

                    if (sum < darkestSum) {
                        darkestSum = sum;
                        darkestColor = c;
                    }
                    if (sum > brightestSum) {
                        brightestSum = sum;
                        brightestColor = c;
                    }
                }
            }

            double avgR = totalR / (double) pixelCount;
            double avgG = totalG / (double) pixelCount;
            double avgB = totalB / (double) pixelCount;

            System.out.println("Pixel count: " + pixelCount);
            System.out.printf("Average R: %.2f, G: %.2f, B: %.2f\n", avgR, avgG, avgB);
            System.out.println("Darkest pixel RGB sum: " + darkestSum +
                    " → color: (R=" + darkestColor.getRed() + ", G=" + darkestColor.getGreen() + ", B=" + darkestColor.getBlue() + ")");
            System.out.println("Brightest pixel RGB sum: " + brightestSum +
                    " → color: (R=" + brightestColor.getRed() + ", G=" + brightestColor.getGreen() + ", B=" + brightestColor.getBlue() + ")");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



/**
 * סופר כמה פיקסלים בתמונה תואמים בדיוק לצבע מסוים
 */
class CountPixelsByColor {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        Color targetColor = new Color(132, 51, 47);
        try {
            BufferedImage img = ImageIO.read(new File(path));
            int count = 0;

            for (int x = 0; x < img.getWidth(); x++) {
                for (int y = 0; y < img.getHeight(); y++) {
                    Color c = new Color(img.getRGB(x, y));
                    if (c.equals(targetColor)) {
                        count++;
                    }
                }
            }
            System.out.println("Occurrences of color (R=" + targetColor.getRed() + ", G=" + targetColor.getGreen() + ", B=" + targetColor.getBlue() + "): " + count);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}




/**
 * מוצא את הצבע הכי שכיח בתמונה (לפי RGB מדויק)
 */
class findMostFrequentColor {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        try {
            BufferedImage img = ImageIO.read(new File(path));
            Map<Integer, Integer> colorCount = new HashMap<>();

            for (int x = 0; x < img.getWidth(); x++) {
                for (int y = 0; y < img.getHeight(); y++) {
                    int rgb = img.getRGB(x, y);
                    colorCount.put(rgb, colorCount.getOrDefault(rgb, 0) + 1);
                }
            }

            int maxCount = 0;
            int mostFrequentRGB = 0;
            for (Map.Entry<Integer, Integer> entry : colorCount.entrySet()) {
                if (entry.getValue() > maxCount) {
                    maxCount = entry.getValue();
                    mostFrequentRGB = entry.getKey();
                }
            }

            Color mostFrequent = new Color(mostFrequentRGB);
            System.out.println("Most frequent color: (R=" + mostFrequent.getRed() + ", G=" + mostFrequent.getGreen() + ", B=" + mostFrequent.getBlue() + ") → " + maxCount + " occurrences");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



/**
 * חותך חלק מהתמונה – איך זה עובד?
 *
 * משתמשים בפונקציה built-in בשם getSubimage כדי לחתוך אזור מהתמונה.
 * לדוגמה: אזור מרכזי, או אזור מוגדר לפי ערכים.
 *
 * - אפשר לשלוט על מיקום וגודל החיתוך דרך המשתנים למעלה
 * - שומרים את התמונה בשם: output_crop.jpg
 */
class CropImage {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        try {
            File input = new File(path);
            BufferedImage img = ImageIO.read(input);

            // הגדרת גודל ומיקום החיתוך
            int cropWidth = img.getWidth() / 2;
            int cropHeight = img.getHeight() / 2;
            int startX = img.getWidth() / 4;
            int startY = img.getHeight() / 4;

            BufferedImage cropped = img.getSubimage(startX, startY, cropWidth, cropHeight);

            ImageIO.write(cropped, "jpg", new File("output_crop.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



/**
 * סופר כמה צבעים שונים יש בתמונה
 *
 * - עובר על כל הפיקסלים
 * - שומר את ה־RGB של כל פיקסל בתוך Set
 * - Set לא שומר כפילויות, לכן מקבלים את מספר הצבעים השונים
 */
class CountUniqueColors {
    public static void main(String[] args) {
        run("src/main/resources/input.jpg");
    }

    public static void run(String path) {
        try {
            File input = new File(path);
            BufferedImage img = ImageIO.read(input);

            Set<Integer> uniqueColors = new HashSet<>();

            for (int x = 0; x < img.getWidth(); x++) {
                for (int y = 0; y < img.getHeight(); y++) {
                    int rgb = img.getRGB(x, y);
                    uniqueColors.add(rgb);
                }
            }

            System.out.println("Total unique colors: " + uniqueColors.size());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}