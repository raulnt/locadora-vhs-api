package controller;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import model.Categoria;
import repository.FitaCategoriaRepository;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

public class FitaCategoriaController implements HttpHandler {

    private final FitaCategoriaRepository repository;
    private final Gson gson;

    public FitaCategoriaController() {
        this.repository = new FitaCategoriaRepository();
        this.gson = new Gson();
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {

        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();

        System.out.println("=================");
        System.out.println("Método recebido: " + method);
        System.out.println("URI: " + path);
        System.out.println("=================");

        // GET /fitas/{id}/categorias
        if ("GET".equals(method)) {

            String[] partes = path.split("/");

            if (partes.length == 4 &&
                "categorias".equals(partes[3])) {

                Integer fitaId =
                        Integer.parseInt(partes[2]);

                List<Categoria> categorias =
                        repository.listarCategoriasDaFita(fitaId);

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
        }

        // POST /fitas/{id}/categorias/{id}
        if ("POST".equals(method)) {

            String[] partes = path.split("/");

            if (partes.length == 5) {

                Integer fitaId =
                        Integer.parseInt(partes[2]);

                Integer categoriaId =
                        Integer.parseInt(partes[4]);

                repository.associar(
                        fitaId,
                        categoriaId
                );

                String resposta =
                        "{\"mensagem\":\"Categoria associada à fita com sucesso\"}";

                exchange.getResponseHeaders()
                        .add("Content-Type", "application/json");

                exchange.sendResponseHeaders(
                        201,
                        resposta.getBytes().length
                );

                exchange.getResponseBody()
                        .write(resposta.getBytes());

                exchange.getResponseBody()
                        .close();

                return;
            }
        }

        exchange.sendResponseHeaders(405, -1);
    }
}