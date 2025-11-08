import io.github.cdimascio.dotenv.Dotenv;
import java.io.*;
import java.net.*;

public class DropboxTeamMembers {

    public static void main(String[] args) {
        HttpURLConnection conn = null;

        try {
            // Load token from .env file
            Dotenv dotenv = Dotenv.load();
            String ACCESS_TOKEN = dotenv.get("DROPBOX_TOKEN");

            if (ACCESS_TOKEN == null || ACCESS_TOKEN.isEmpty()) {
                throw new RuntimeException("Access token not found in .env file!");
            }

            // Dropbox API endpoint
            URL url = new URL("https://api.dropboxapi.com/2/team/members/list");
            conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty("Authorization", "Bearer " + ACCESS_TOKEN);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String jsonInput = "{\"limit\": 10}";
            try (OutputStream os = conn.getOutputStream()) {
                os.write(jsonInput.getBytes("utf-8"));
            }

            int responseCode = conn.getResponseCode();
            System.out.println("Response Code: " + responseCode);

            BufferedReader reader = new BufferedReader(new InputStreamReader(
                    (responseCode >= 200 && responseCode < 300)
                            ? conn.getInputStream()
                            : conn.getErrorStream()
            ));

            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            System.out.println("Response: " + response.toString());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (conn != null) conn.disconnect();
        }
    }
}
