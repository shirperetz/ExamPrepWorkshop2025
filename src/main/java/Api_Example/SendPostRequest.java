package Api_Example;

import okhttp3.*;
import org.json.JSONObject;

public class SendPostRequest {


    public static final String ID = "";

    public static String BASE_URL = "https://app.seker.live/fm1/";

    public static void main(String[] args) {
        String response = ApiRequestPostMessage("somthing");
    }


    public static String ApiRequestPostMessage(String message) {

        OkHttpClient client = new OkHttpClient();

        // שלב 1: בניית גוף הבקשה (JSON)
        JSONObject json = new JSONObject();
        json.put("id", ID);
        json.put("text", message);

        RequestBody body = RequestBody.create(
                json.toString(),                                    // התוכן
                MediaType.parse("application/json")      // סוג המדיה
        );

        // שלב 3: שליחת הבקשה וקריאת התשובה
        Request request = new Request.Builder()
                .url(BASE_URL + "send-message")
                .post(body)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                System.err.println("שגיאה בבקשה: קוד " + response.code());
                return null;
            }

            // שלב 4: עיבוד התשובה (Parsing JSON)
            JSONObject jsonResponse = new JSONObject(response.body().string());
            return jsonResponse.getString("extra");

        } catch (Exception e) {
            System.err.println("שגיאה כללית: " + e.getMessage());
            return null;
        }

    }

}

