import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.Gson;

public class ConsultaAPI {

    public Moneda buscarConversion(String base, String destino){

        String apiKey = "80d9f87b33f6979a9263ccd8";
        String direccion = "https://v6.exchangerate-api.com/v6/" +
                apiKey + "/pair/" + base + "/" + destino;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(direccion))
                .build();

        try {

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            return new Gson().fromJson(response.body(), Moneda.class);

        } catch (Exception e){
            throw new RuntimeException("No fue posible obtener la conversión.");
        }
    }
}