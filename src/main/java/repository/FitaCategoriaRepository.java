package repository;

import database.ConnectionFactory;
import model.Categoria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FitaCategoriaRepository {

    public void associar(
            Integer fitaId,
            Integer categoriaId
    ) {

        String sql = """
                INSERT INTO fita_categoria
                (fita_id, categoria_id)
                VALUES (?, ?)
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, fitaId);
            stmt.setInt(2, categoriaId);

            stmt.executeUpdate();

            System.out.println(
                    "Categoria associada à fita!"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Categoria> listarCategoriasDaFita(Integer fitaId) {

        List<Categoria> categorias = new ArrayList<>();

        String sql = """
                SELECT c.id, c.nome
                FROM categoria c
                INNER JOIN fita_categoria fc
                ON c.id = fc.categoria_id
                WHERE fc.fita_id = ?
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, fitaId);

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