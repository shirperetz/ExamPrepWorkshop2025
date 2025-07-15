package Api_Example;

import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONObject;

public class Main {

    public static final String ID = "";

    public static String BASE_URL = "https://app.seker.live/fm1/";

    public static void main(String[] args) {
        ApiRequestGetMessage("somthing");
    }

    public static String ApiRequestGetMessage(String message){
        try {
            OkHttpClient client = new OkHttpClient();

            HttpUrl.Builder builder = HttpUrl.parse(BASE_URL).newBuilder();

            builder.addQueryParameter("id", ID);

            builder.addQueryParameter("text", message);


            HttpUrl url = builder.build();

            Request request = new Request.Builder()
                    .url(url)
                    .build();

            Response response = client.newCall(request).execute();

            if (!response.isSuccessful()) {
                System.err.println("שגיאה בבקשה: קוד " + response.code());
                return null;
            }

            JSONObject jsonObject = new JSONObject(response.body().string());
            System.out.println(jsonObject);


            return jsonObject.getString("extra");


        } catch (Exception e) {
            System.err.println("שגיאה כללית: " + e.getMessage());
            return null;
        }
    }

}
