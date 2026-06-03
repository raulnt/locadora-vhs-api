package repository;

import database.ConnectionFactory;
import model.Locacao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class LocacaoRepository {

    public void salvar(Locacao locacao) {

        String sql = """
                INSERT INTO locacao
                (cliente_id, data_locacao, data_devolucao)
                VALUES (?, ?, ?)
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, locacao.getClienteId());
            stmt.setString(2, locacao.getDataLocacao());
            stmt.setString(3, locacao.getDataDevolucao());

            stmt.executeUpdate();

            System.out.println("Locação salva!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Locacao> listarTodos() {

        List<Locacao> locacoes = new ArrayList<>();

        String sql = """
                SELECT *
                FROM locacao
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Locacao locacao = new Locacao(
                        rs.getInt("id"),
                        rs.getInt("cliente_id"),
                        rs.getString("data_locacao"),
                        rs.getString("data_devolucao")
                );

                locacoes.add(locacao);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return locacoes;
    }

    public List<Locacao> listarPorCliente(Integer clienteId) {

        List<Locacao> locacoes = new ArrayList<>();

        String sql = """
                SELECT *
                FROM locacao
                WHERE cliente_id = ?
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, clienteId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Locacao locacao = new Locacao(
                        rs.getInt("id"),
                        rs.getInt("cliente_id"),
                        rs.getString("data_locacao"),
                        rs.getString("data_devolucao")
                );

                locacoes.add(locacao);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return locacoes;
    }
}