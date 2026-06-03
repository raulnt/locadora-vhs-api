package repository;

import database.ConnectionFactory;
import model.Categoria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CategoriaRepository {

    public void salvar(Categoria categoria) {

        String sql = """
                INSERT INTO categoria(nome)
                VALUES(?)
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, categoria.getNome());

            stmt.executeUpdate();

            System.out.println("Categoria salva!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Categoria> listarTodos() {

        List<Categoria> categorias = new ArrayList<>();

        String sql = """
                SELECT *
                FROM categoria
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Categoria categoria = new Categoria(
                        rs.getInt("id"),
                        rs.getString("nome")
                );

                categorias.add(categoria);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return categorias;
    }
}