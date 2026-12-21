import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpClientUT4 {
    public static void main(String[] args) {
        try {
            // Instancia cliente
            HttpClient cliente = HttpClient.newHttpClient();

            // Instancia GET con el link de donde obtener los datos
            HttpRequest peticionGet = HttpRequest.newBuilder()
                    .uri(URI.create("https://jsonplaceholder.typicode.com/posts/1"))
                    .GET()
                    .build();

            // Se obtienen los datos del GET junto a texto plano
            HttpResponse<String> respuestaGet = cliente.send(peticionGet, HttpResponse.BodyHandlers.ofString());
            System.out.println("Codigo de estado: " + respuestaGet.statusCode());
            System.out.println("Cabeceras: " + respuestaGet.headers());
            System.out.println("Cuerpo: " + respuestaGet.body());

            // Instancia POST con el link donde subir los datos
            HttpRequest peticionPost = HttpRequest.newBuilder()
                    .uri(URI.create("https://jsonplaceholder.typicode.com/posts"))

                    // Se avisa al servidor que el contenido es un JSON
                    .header("Content-Type", "application/json")

                    // Se adapatan los datos a JSON
                    .POST(HttpRequest.BodyPublishers
                            .ofString("{\"userId\":\"Prueba\",\"id\":\"1\",\"title\":\"foo\",\"body\":\"bar\"}"))
                    .build();

            // Se obtienen los datos del POST junto a texto plano
            HttpResponse<String> respuestaPost = cliente.send(peticionPost, HttpResponse.BodyHandlers.ofString());
            System.out.println("Codigo de estado: " + respuestaPost.statusCode());
            System.out.println("Cuerpo json: " + respuestaPost.body());

        } catch (Exception e) {
            // En caso de error se muestra el error
            e.printStackTrace();
        }

    }
}