package Api_Example;

import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;

public class SendGetRequest {

    public static final String ID = "";

    public static String BASE_URL = "https://app.seker.live/fm1/";

    public static final String ENDPOINT_SEND = "send-message"; // לשנות לפי הקונפיגורציה (להשתמש אם צריך)

    public static void main(String[] args) {
        String response = ApiRequestGetMessage("somthing");
    }

    public static String ApiRequestGetMessage(String message){
        try {
            OkHttpClient client = new OkHttpClient();

            // בניית כתובת הבקשה (URL מלא)
            HttpUrl.Builder builder = HttpUrl.parse(BASE_URL + ENDPOINT_SEND).newBuilder();

            // הוספת פרמטרים ל־URL (query params) – הספרייה מטפלת בסימנים כמו & ו־?
            builder.addQueryParameter("id", ID);

            builder.addQueryParameter("text", message);


            HttpUrl url = builder.build();

            // בניית בקשה
            Request request = new Request.Builder()
                    .url(url)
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


            // ======== דוגמאות של שליפת טיפוסים שונים ==========

            // 🔹 מחרוזת רגילה
            if (jsonObject.has("extra")) {
                String extra = jsonObject.getString("extra");
                System.out.println("extra: " + extra);
            }

            // 🔹 מספר שלם
            if (jsonObject.has("number")) {
                int number = jsonObject.getInt("number");
                System.out.println("number: " + number);
            }

            // 🔹 ערך בוליאני
            if (jsonObject.has("success")) {
                boolean success = jsonObject.getBoolean("success");
                System.out.println("success: " + success);
            }

            // 🔹 אובייקט פנימי
            if (jsonObject.has("user")) {
                JSONObject userObj = jsonObject.getJSONObject("user");
                System.out.println("user.name: " + userObj.getString("name"));
                System.out.println("user.age: " + userObj.getInt("age"));
            }

            // 🔹 מערך JSON
            if (jsonObject.has("items")) {
                JSONArray items = jsonObject.getJSONArray("items");
                for (int i = 0; i < items.length(); i++) {
                    System.out.println("item " + i + ": " + items.getString(i));
                }
            }

            // ======== דוגמאות של שליפת טיפוסים שונים ==========


            return jsonObject.getString("extra");


        } catch (Exception e) {
            System.err.println("שגיאה כללית: " + e.getMessage());
            return null;
        }
    }

}
