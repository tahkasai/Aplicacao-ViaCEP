package Client;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ClientCep {
    private final HttpClient cliente = HttpClient.newHttpClient();

    public String buscarCEP(String cep) throws IOException, InterruptedException {
        HttpRequest requesicao = HttpRequest.newBuilder()
                .uri(URI.create("https://viacep.com.br/ws/"+cep+"/json/"))
                .build();

        HttpResponse<String> resposta = cliente.send(requesicao,HttpResponse.BodyHandlers.ofString());

        return resposta.body();
    }
}
