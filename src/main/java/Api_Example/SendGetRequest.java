package Api_Example;

import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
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


            return jsonObject.getString("extra");


        } catch (Exception e) {
            System.err.println("שגיאה כללית: " + e.getMessage());
            return null;
        }
    }

}
