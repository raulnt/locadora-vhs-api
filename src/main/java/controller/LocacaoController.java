package controller;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import model.Locacao;
import repository.LocacaoRepository;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class LocacaoController implements HttpHandler {

    private final LocacaoRepository repository;
    private final Gson gson;

    public LocacaoController() {
        this.repository = new LocacaoRepository();
        this.gson = new Gson();
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {

        String method = exchange.getRequestMethod();

        System.out.println("=================");
        System.out.println("Método recebido: " + method);
        System.out.println("=================");

        // GET /locacoes
        if ("GET".equals(method)) {

            List<Locacao> locacoes =
                    repository.listarTodos();

            String json =
                    gson.toJson(locacoes);

            exchange.getResponseHeaders()
                    .add("Content-Type", "application/json");

            exchange.sendResponseHeaders(
                    200,
                    json.getBytes().length
            );

            OutputStream output =
                    exchange.getResponseBody();

            output.write(json.getBytes());
            output.close();

            return;
        }

        // POST /locacoes
        if ("POST".equals(method)) {

            Locacao locacao = gson.fromJson(
                    new InputStreamReader(
                            exchange.getRequestBody(),
                            StandardCharsets.UTF_8
                    ),
                    Locacao.class
            );

            repository.salvar(locacao);

            String resposta =
                    "{\"mensagem\":\"Locação cadastrada com sucesso\"}";

            exchange.getResponseHeaders()
                    .add("Content-Type", "application/json");

            exchange.sendResponseHeaders(
                    201,
                    resposta.getBytes().length
            );

            OutputStream output =
                    exchange.getResponseBody();

            output.write(resposta.getBytes());
            output.close();

            return;
        }

        exchange.sendResponseHeaders(405, -1);
    }
}