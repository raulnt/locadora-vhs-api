package controller;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import model.Categoria;
import repository.CategoriaRepository;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class CategoriaController implements HttpHandler {

    private final CategoriaRepository repository;
    private final Gson gson;

    public CategoriaController() {
        this.repository = new CategoriaRepository();
        this.gson = new Gson();
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {

        String method = exchange.getRequestMethod();

        System.out.println("=================");
        System.out.println("Método recebido: " + method);
        System.out.println("=================");

        if ("GET".equals(method)) {

            List<Categoria> categorias =
                    repository.listarTodos();

            String json =
                    gson.toJson(categorias);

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

        if ("POST".equals(method)) {

            Categoria categoria = gson.fromJson(
                    new InputStreamReader(
                            exchange.getRequestBody(),
                            StandardCharsets.UTF_8
                    ),
                    Categoria.class
            );

            repository.salvar(categoria);

            String resposta =
                    "{\"mensagem\":\"Categoria cadastrada com sucesso\"}";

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