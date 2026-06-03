import com.sun.net.httpserver.HttpServer;
import controller.CategoriaController;
import controller.ClienteController;
import controller.FitaCategoriaController;
import controller.FitaVHSController;
import controller.LocacaoController;
import database.DatabaseInitializer;

import java.net.InetSocketAddress;

public class Main {

    public static void main(String[] args) throws Exception {

        DatabaseInitializer.initialize();

        HttpServer server =
                HttpServer.create(
                        new InetSocketAddress(8080),
                        0
                );

        // Clientes
        server.createContext(
                "/clientes",
                new ClienteController()
        );

        // Categorias
        server.createContext(
                "/categorias",
                new CategoriaController()
        );

        // CRUD de fitas
        server.createContext(
                "/fitas",
                new FitaVHSController()
        );

        // Relacionamento Fita ↔ Categoria
        server.createContext(
                "/fitas/",
                new FitaCategoriaController()
        );

        // Locações
        server.createContext(
                "/locacoes",
                new LocacaoController()
        );

        server.setExecutor(null);

        server.start();

        System.out.println("=================================");
        System.out.println("Servidor iniciado!");
        System.out.println("http://localhost:8080/clientes");
        System.out.println("http://localhost:8080/fitas");
        System.out.println("http://localhost:8080/categorias");
        System.out.println("http://localhost:8080/locacoes");
        System.out.println("=================================");
    }
}