import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

public class HttpClientSynchronous {

    private static final HttpClient httpClient = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_1_1)
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public static void main(String[] args) throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create("https://httpbin.org/get"))
                .setHeader("User-Agent", "Java 11 HttpClient Bot") // add request header
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        // print response headers
        HttpHeaders headers = response.headers();
        /*headers.map().forEach((k, v) -> System.out.println(k + ":" + v));*/
        Map<String, List<String>> mapa = headers.map();

        //COpia del mapa
        Map<String, List<String>> nuevoMapa = new HashMap<>(mapa);
        // Agregar nuevos headers
        nuevoMapa.put("Set-Cookie", new ArrayList<>());
        nuevoMapa.get("Set-Cookie").add("Max-Age=0");
        nuevoMapa.get("Set-Cookie").add("id=123");
        nuevoMapa.get("Set-Cookie").add("theme=dark");
        // Imprimir con forEach
        nuevoMapa.forEach((k, v) -> {
            System.out.println(k + ":" + v);
        });


        Iterator<Map.Entry<String, List<String>>> it = mapa.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<String, List<String>> entry = it.next();
            String key = entry.getKey();
            List<String> value = entry.getValue();

            System.out.println(key + ":" + value);
        }

        // print status code
        System.out.println(response.statusCode());

        // print response body
        System.out.println(response.body());

    }

}
