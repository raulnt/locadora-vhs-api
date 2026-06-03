package controller;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import model.Cliente;
import model.Locacao;
import repository.ClienteRepository;
import repository.LocacaoRepository;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ClienteController implements HttpHandler {

    private final ClienteRepository repository;
    private final LocacaoRepository locacaoRepository;
    private final Gson gson;

    public ClienteController() {
        this.repository = new ClienteRepository();
        this.locacaoRepository = new LocacaoRepository();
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

            // GET /clientes/{id}/locacoes
            if (path.matches("/clientes/\\d+/locacoes")) {

                String[] partes = path.split("/");

                Integer clienteId =
                        Integer.parseInt(partes[2]);

                List<Locacao> locacoes =
                        locacaoRepository.listarPorCliente(clienteId);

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

            // GET /clientes/{id}
            if (path.matches("/clientes/\\d+")) {

                Integer id = Integer.parseInt(
                        path.substring(path.lastIndexOf("/") + 1)
                );

                Cliente cliente = repository.buscarPorId(id);

                if (cliente == null) {
                    exchange.sendResponseHeaders(404, -1);
                    return;
                }

                String json = gson.toJson(cliente);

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

            // GET /clientes
            List<Cliente> clientes =
                    repository.listarTodos();

            String json =
                    gson.toJson(clientes);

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

            Cliente cliente = gson.fromJson(
                    new InputStreamReader(
                            exchange.getRequestBody(),
                            StandardCharsets.UTF_8
                    ),
                    Cliente.class
            );

            repository.salvar(cliente);

            String resposta =
                    "{\"mensagem\":\"Cliente cadastrado com sucesso\"}";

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

        // DELETE
        if ("DELETE".equals(method)) {

            if (path.matches("/clientes/\\d+")) {

                Integer id = Integer.parseInt(
                        path.substring(path.lastIndexOf("/") + 1)
                );

                repository.deletar(id);

                exchange.sendResponseHeaders(204, -1);

                return;
            }
        }

        // PUT
        if ("PUT".equals(method)) {

            if (path.matches("/clientes/\\d+")) {

                Integer id = Integer.parseInt(
                        path.substring(path.lastIndexOf("/") + 1)
                );

                Cliente cliente = gson.fromJson(
                        new InputStreamReader(
                                exchange.getRequestBody(),
                                StandardCharsets.UTF_8
                        ),
                        Cliente.class
                );

                cliente.setId(id);

                repository.atualizar(cliente);

                String resposta =
                        "{\"mensagem\":\"Cliente atualizado com sucesso\"}";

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

        exchange.sendResponseHeaders(405, -1);
    }
}