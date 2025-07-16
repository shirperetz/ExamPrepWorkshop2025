package e_3;

import org.json.JSONArray;

public class Main {

    public static void main(String[] args) {
        JSONArray data = SendGetRequest.ApiRequestGetMessage();

        if (data == null) {
            System.out.println("שגיאה בשליפת הנתונים");
            return;
        }

        int sum = 0;
        for (int i = 0; i < data.length(); i++) {
            sum += data.getInt(i);
        }

        String result = String.valueOf(sum);
        System.out.println("Result (sum of data): " + result);


        JSONArray data2 = SendGetRequest2.ApiRequestGetMessage(result);

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < data2.length(); i++) {
            int num = data2.getInt(i);
            if (num > max) {
                max = num;
            }
        }

        String result2 = String.valueOf(max);

        SendGetRequest3.ApiRequestGetMessage(result2);
    }
}
