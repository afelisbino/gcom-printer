package interfaces;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public interface ApiCliente {

    public static CompletableFuture<String> realizarRequisicaoGet(String url, String recurso, String token, String params){
        HttpClient client = HttpClient.newHttpClient();

        String urlRequisicao = (params == null ? url + recurso + "?" +"Token=" + token : url + recurso + "?" + params + "&Token=" + token);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlRequisicao))
                .timeout(Duration.ofMinutes(2))
                .header("Content-Type", "application/json")
                .build();

        return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body);
    }

    public static String realizarRequisicaoPost(String url, String recurso, String dados) throws ExecutionException, InterruptedException {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url + recurso))
                .timeout(Duration.ofMinutes(2))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(dados))
                .build();

        CompletableFuture<HttpResponse<String>> futureResponse = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());

        HttpResponse<String> response = futureResponse.get();

        return response.body();
    }

}
