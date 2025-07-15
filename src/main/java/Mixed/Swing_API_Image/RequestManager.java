package Mixed.Swing_API_Image;

import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONObject;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.URL;

public class RequestManager {

    public static String BASE_URL = "https://dog.ceo/api/breeds/image/random";


    public static BufferedImage fetchImageFromJson() {
        try {
            OkHttpClient client = new OkHttpClient();

            // בניית בקשה
            Request request = new Request.Builder()
                    .url(BASE_URL)
                    .build();

            // שליחת הבקשה
            Response response = client.newCall(request).execute();

            if (!response.isSuccessful()) {
                System.err.println("שגיאה בבקשה: קוד " + response.code());
                return null;
            }

            // קריאת התגובה כ־JSON
            JSONObject jsonObject = new JSONObject(response.body().string());

            System.out.println(jsonObject);     // הדפסה לצורך בדיקה

            String imageUrl = jsonObject.getString("message");
            System.out.println(imageUrl);

            // שלח בקשת GET לכתובת של התמונה - בשביל לקבל את התמונה
            BufferedImage img = ImageIO.read(new URL(imageUrl));;

            return img;


        } catch (Exception e) {
            System.err.println("⚠️ שגיאה כללית: " + e.getMessage());
            return null;
        }

    }

}
