package controller;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import model.FitaVHS;
import repository.FitaVHSRepository;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class FitaVHSController implements HttpHandler {

    private final FitaVHSRepository repository;
    private final Gson gson;

    public FitaVHSController() {
        this.repository = new FitaVHSRepository();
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

        // GET
        if ("GET".equals(method)) {

            // GET /fitas/{id}
            if (path.matches("/fitas/\\d+")) {

                Integer id = Integer.parseInt(
                        path.substring(path.lastIndexOf("/") + 1)
                );

                FitaVHS fita = repository.buscarPorId(id);

                if (fita == null) {
                    exchange.sendResponseHeaders(404, -1);
                    return;
                }

                String json = gson.toJson(fita);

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

            // GET /fitas
            List<FitaVHS> fitas = repository.listarTodos();

            String json = gson.toJson(fitas);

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

        // POST
        if ("POST".equals(method)) {

            FitaVHS fita = gson.fromJson(
                    new InputStreamReader(
                            exchange.getRequestBody(),
                            StandardCharsets.UTF_8
                    ),
                    FitaVHS.class
            );

            repository.salvar(fita);

            String resposta =
                    "{\"mensagem\":\"Fita cadastrada com sucesso\"}";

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

        // PUT
        if ("PUT".equals(method)) {

            if (path.matches("/fitas/\\d+")) {

                Integer id = Integer.parseInt(
                        path.substring(path.lastIndexOf("/") + 1)
                );

                FitaVHS fita = gson.fromJson(
                        new InputStreamReader(
                                exchange.getRequestBody(),
                                StandardCharsets.UTF_8
                        ),
                        FitaVHS.class
                );

                fita.setId(id);

                repository.atualizar(fita);

                String resposta =
                        "{\"mensagem\":\"Fita atualizada com sucesso\"}";

                exchange.getResponseHeaders()
                        .add("Content-Type", "application/json");

                exchange.sendResponseHeaders(
                        200,
                        resposta.getBytes().length
                );

                OutputStream output =
                        exchange.getResponseBody();

                output.write(resposta.getBytes());
                output.close();

                return;
            }
        }

        // DELETE
        if ("DELETE".equals(method)) {

            if (path.matches("/fitas/\\d+")) {

                Integer id = Integer.parseInt(
                        path.substring(path.lastIndexOf("/") + 1)
                );

                repository.deletar(id);

                exchange.sendResponseHeaders(204, -1);

                return;
            }
        }

        exchange.sendResponseHeaders(405, -1);
    }
}