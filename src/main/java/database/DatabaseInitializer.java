package database;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initialize() {

        try (
            Connection conn = ConnectionFactory.getConnection();
            Statement stmt = conn.createStatement()
        ) {

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS pessoa (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nome TEXT NOT NULL
                )
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS cliente (
                    id INTEGER PRIMARY KEY,
                    telefone TEXT,
                    FOREIGN KEY(id) REFERENCES pessoa(id)
                )
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS funcionario (
                    id INTEGER PRIMARY KEY,
                    cargo TEXT,
                    FOREIGN KEY(id) REFERENCES pessoa(id)
                )
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS fita_vhs (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    titulo TEXT NOT NULL,
                    ano_lancamento INTEGER
                )
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS categoria (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nome TEXT NOT NULL
                )
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS fita_categoria (
                    fita_id INTEGER,
                    categoria_id INTEGER,

                    PRIMARY KEY(fita_id, categoria_id),

                    FOREIGN KEY(fita_id) REFERENCES fita_vhs(id),
                    FOREIGN KEY(categoria_id) REFERENCES categoria(id)
                )
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS locacao (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    cliente_id INTEGER,
                    data_locacao TEXT,
                    data_devolucao TEXT,

                    FOREIGN KEY(cliente_id)
                    REFERENCES cliente(id)
                )
            """);

            System.out.println("Banco inicializado!");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }
}