package vpp.vac.gptchat.util;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;
import org.json.JSONArray;

public class HttpRequest {
    public static String askGpt(String prompt) throws Exception {
        String apiKey = vpp.vac.gptchat.main.Main.config.getToken();
        String endpoint = "https://api.openai.com/v1/chat/completions";

        
        JSONObject payload = new JSONObject();
        payload.put("model", "gpt-3.5-turbo");

        JSONArray messages = new JSONArray();
        JSONObject userMessage = new JSONObject();
        userMessage.put("role", "user");
        userMessage.put("content", prompt);
        messages.put(userMessage);

        payload.put("messages", messages);

        URL url = new URL(endpoint);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setRequestProperty("Authorization", "Bearer " + apiKey);
        conn.setDoOutput(true);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(payload.toString().getBytes(StandardCharsets.UTF_8));
        }

        int responseCode = conn.getResponseCode();
        InputStream inputStream = (responseCode == 200)
                ? conn.getInputStream()
                : conn.getErrorStream(); 

        try (BufferedReader in = new BufferedReader(new InputStreamReader(inputStream))) {
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                response.append(line);
            }

            if (responseCode != 200) {
                throw new RuntimeException("OpenAI API error (" + responseCode + "): " + response);
            }

            return response.toString();
        }
    }




    public static String getResponse(String prompt) throws Exception {
        String jsonString = askGpt(prompt);
        JSONObject json = new JSONObject(jsonString);
        JSONArray choices = json.getJSONArray("choices");
        if (choices.length() > 0) {
            JSONObject message = choices.getJSONObject(0).getJSONObject("message");
            return message.getString("content");
        }
        return "";
    }
}