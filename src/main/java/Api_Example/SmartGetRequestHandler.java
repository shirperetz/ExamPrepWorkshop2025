package Api_Example;

import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.*;

public class SmartGetRequestHandler {

    public static final String ID = "";
    public static final String BASE_URL = "https://app.seker.live/fm1/";
    public static final String ENDPOINT = "send-message";

    public static void main(String[] args) {
        handleSmartJsonResponse("hello world");
    }

    public static void handleSmartJsonResponse(String message) {
        try {
            OkHttpClient client = new OkHttpClient();

            // רק דוגמא - להחליף כתובת ופרמטרים לפי צורך
            HttpUrl.Builder builder = HttpUrl.parse(BASE_URL + ENDPOINT).newBuilder();
            builder.addQueryParameter("id", ID);
            builder.addQueryParameter("text", message);
            HttpUrl url = builder.build();

            Request request = new Request.Builder()
                    .url(url)
                    .build();

            Response response = client.newCall(request).execute();

            if (!response.isSuccessful()) {
                System.err.println("❌ שגיאה בבקשה: קוד " + response.code());
                return;
            }

            String responseBody = response.body().string();
            System.out.println("🟡 Raw Response: " + responseBody);

            // מנסה לזהות מה סוג ה־JSON שקיבלנו
            Object parsed = new JSONTokener(responseBody).nextValue();

            // ================================
            // 🟩 1. JSON Object
            // דוגמה:
            // {
            //   "name": "Nehorai",
            //   "age": 24
            // }
            // ================================
            if (parsed instanceof JSONObject) {
                JSONObject obj = (JSONObject) parsed;
                System.out.println("✅ סוג: JSON OBJECT");

                // דוגמה: הדפסה של כל השדות
                for (String key : obj.keySet()) {
                    System.out.println("🔹 " + key + ": " + obj.get(key));
                }
            }

            // ================================
            // 🟦 2. JSON Array
            // דוגמה:
            // [
            //   {"id": 1, "text": "Hi"},
            //   {"id": 2, "text": "Bye"}
            // ]
            // ================================
            else if (parsed instanceof JSONArray) {
                JSONArray arr = (JSONArray) parsed;
                System.out.println("✅ סוג: JSON ARRAY");

                for (int i = 0; i < arr.length(); i++) {
                    JSONObject item = arr.getJSONObject(i);
                    System.out.println("📦 אובייקט #" + (i + 1));
                    for (String key : item.keySet()) {
                        System.out.println("   " + key + ": " + item.get(key));
                    }
                }
            }

            // ================================
            // 🟨 3. ערך פשוט (Raw type)
            // דוגמה:
            // "OK"     או     123     או     true
            // ================================
            else if (parsed instanceof String || parsed instanceof Number || parsed instanceof Boolean) {
                System.out.println("✅ סוג: ערך פשוט (Raw type)");
                System.out.println("➡️ תוכן: " + parsed.toString());
            }

            // ================================
            // ❓ 4. סוג לא מזוהה
            // ================================
            else {
                System.err.println("⚠️ סוג תגובה לא מזוהה: " + parsed.getClass().getName());
            }

        } catch (Exception e) {
            System.err.println("❌ שגיאה כללית: " + e.getMessage());
        }
    }
}
