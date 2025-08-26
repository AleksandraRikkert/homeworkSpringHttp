import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Slf4j
public class TodoClient {

    public void get() {

        try (HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://jsonplaceholder.typicode.com/todos"))
                .GET()
                .build();

            CompletableFuture<HttpResponse<String>> response = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());

            ObjectMapper objectMapper = new ObjectMapper();
            List<Todo> todos = objectMapper.readValue(response.get().body(), new TypeReference<>() {});

            System.out.println("GET");
            System.out.println("Response Code: " + response.get().statusCode());
            System.out.println("Response Body: ");
            for (int i = 0; i < 5; i++) {
                Todo todo = todos.get(i);
                System.out.println("{\"id\":" + todo.getId() + " \"title\": " + todo.getTitle() + "}");
            }
            System.out.println("_________________________________________________________________");

        } catch (Exception e) {
            log.error(e.getMessage());
            e.printStackTrace(System.out);
        }
    }

    public void post(Todo todo) {
        try (HttpClient client = HttpClient.newHttpClient()){

            ObjectMapper objectMapper = new ObjectMapper();
            String body = objectMapper.writeValueAsString(todo);
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://jsonplaceholder.typicode.com/todos"))
                .header("Content-Type", "application/json; utf 8")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

            CompletableFuture<HttpResponse<String>> response = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("POST");
            System.out.println("Response Code: " + response.get().statusCode());
            System.out.println("Response Body: " + response.get().body());
            System.out.println("_________________________________________________________________");

        }catch (Exception e) {
            log.error(e.getMessage());
            e.printStackTrace(System.out);
        }
    }

    public void put(Todo todo) {
        try (HttpClient client = HttpClient.newHttpClient()) {
            ObjectMapper objectMapper = new ObjectMapper();
            String body = objectMapper.writeValueAsString(todo);
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://jsonplaceholder.typicode.com/todos/1"))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(body))
                .build();

            CompletableFuture<HttpResponse<String>> response = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("PUT");
            System.out.println("Response Code: " + response.get().statusCode());
            System.out.println("Response Body: " + response.get().body());
            System.out.println("_________________________________________________________________");

        }catch (Exception e) {
            log.error(e.getMessage());
            e.printStackTrace(System.out);
        }
    }

    public void delete() {
        try (HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://jsonplaceholder.typicode.com/todos/1"))
                .DELETE()
                .build();

            CompletableFuture<HttpResponse<String>> response = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("DELETE");
            System.out.println("Response Code: " + response.get().statusCode());
            System.out.println("_________________________________________________________________");

        }catch (Exception e) {
            log.error(e.getMessage());
            e.printStackTrace(System.out);
        }
    }
}
