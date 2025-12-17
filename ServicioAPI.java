import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ServicioAPI {

    public static double obtenerTasa(String base, String destino) {

        String urlStr = "https://open.er-api.com/v6/latest/" + base;

        try {
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(conn.getInputStream()));

            StringBuilder json = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }
            reader.close();

            JsonObject obj = JsonParser
                    .parseString(json.toString())
                    .getAsJsonObject();

            return obj
                    .getAsJsonObject("rates")
                    .get(destino)
                    .getAsDouble();

        } catch (Exception e) {
            System.out.println("❌ Error al obtener la tasa desde la API");
            return 0;
        }
    }
}