package repository;

import database.ConnectionFactory;
import model.FitaVHS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FitaVHSRepository {

    public void salvar(FitaVHS fita) {

        String sql = """
                INSERT INTO fita_vhs
                (titulo, ano_lancamento)
                VALUES (?, ?)
                """;

        try (
                Connection conn =
                        ConnectionFactory.getConnection();

                PreparedStatement stmt =
                        conn.prepareStatement(sql)
        ) {

            stmt.setString(1, fita.getTitulo());
            stmt.setInt(2, fita.getAnoLancamento());

            stmt.executeUpdate();

            System.out.println("Fita salva com sucesso!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<FitaVHS> listarTodos() {

        List<FitaVHS> fitas = new ArrayList<>();

        String sql = """
                SELECT *
                FROM fita_vhs
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                FitaVHS fita = new FitaVHS(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getInt("ano_lancamento")
                );

                fitas.add(fita);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return fitas;
    }

    public FitaVHS buscarPorId(Integer id) {

        String sql = """
                SELECT *
                FROM fita_vhs
                WHERE id = ?
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                return new FitaVHS(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getInt("ano_lancamento")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public void atualizar(FitaVHS fita) {

        String sql = """
                UPDATE fita_vhs
                SET titulo = ?, ano_lancamento = ?
                WHERE id = ?
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, fita.getTitulo());
            stmt.setInt(2, fita.getAnoLancamento());
            stmt.setInt(3, fita.getId());

            stmt.executeUpdate();

            System.out.println("Fita atualizada!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deletar(Integer id) {

        String sql = """
                DELETE FROM fita_vhs
                WHERE id = ?
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

            System.out.println("Fita removida!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}