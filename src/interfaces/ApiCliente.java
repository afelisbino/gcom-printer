package interfaces;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import org.json.JSONObject;

public interface ApiCliente {
	
	public static JSONObject realizarRequisicaoGet(String url, String recurso, String token, String params) {
		
		HttpClient client = HttpClient.newHttpClient();

		String urlRequisicao = (params == null ? url + recurso + "?" + "Token=" + token
				: url + recurso + "?" + params + "&Token=" + token);

		HttpRequest request = HttpRequest.newBuilder().version(HttpClient.Version.HTTP_2).GET()
				.uri(URI.create(urlRequisicao)).timeout(Duration.ofMinutes(2)).build();

		return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
				.thenApply(HttpResponse::body)
				.thenApply(JSONObject::new)
				.exceptionally(throwable -> {
					System.out.println("Exceptionally message: " + throwable.getMessage());
					return null;
				}).join();
	}

	public static JSONObject realizarRequisicaoPost(String url, String recurso, String dados) {
		
		HttpClient client = HttpClient.newHttpClient();

		HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url + recurso)).version(HttpClient.Version.HTTP_2)
				.timeout(Duration.ofMinutes(2)).header("Content-Type", "application/json")
				.POST(HttpRequest.BodyPublishers.ofString(dados)).build();

		return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
				.thenApply(HttpResponse::body)
				.thenApply(JSONObject::new)
				.exceptionally(throwable -> {
					System.out.println("Exceptionally message: " + throwable.getMessage());
					return null;
				}).join();

	}

}
