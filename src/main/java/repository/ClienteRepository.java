package repository;

import database.ConnectionFactory;
import model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepository {

    public void salvar(Cliente cliente) {

        String sqlPessoa =
                "INSERT INTO pessoa(nome) VALUES(?)";

        String sqlCliente =
                "INSERT INTO cliente(id, telefone) VALUES(?, ?)";

        try (
                Connection conn = ConnectionFactory.getConnection()
        ) {

            PreparedStatement stmtPessoa =
                    conn.prepareStatement(
                            sqlPessoa,
                            PreparedStatement.RETURN_GENERATED_KEYS
                    );

            stmtPessoa.setString(1, cliente.getNome());

            stmtPessoa.executeUpdate();

            ResultSet rs = stmtPessoa.getGeneratedKeys();

            int idGerado = 0;

            if (rs.next()) {
                idGerado = rs.getInt(1);
            }

            PreparedStatement stmtCliente =
                    conn.prepareStatement(sqlCliente);

            stmtCliente.setInt(1, idGerado);
            stmtCliente.setString(2, cliente.getTelefone());

            stmtCliente.executeUpdate();

            System.out.println("Cliente salvo com sucesso!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Cliente buscarPorId(Integer id) {

        String sql = """
            SELECT p.id, p.nome, c.telefone
            FROM pessoa p
            INNER JOIN cliente c
            ON p.id = c.id
            WHERE p.id = ?
        """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                return new Cliente(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("telefone")
                );

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<Cliente> listarTodos() {

        List<Cliente> clientes = new ArrayList<>();

        String sql = """
            SELECT p.id, p.nome, c.telefone
            FROM pessoa p
            INNER JOIN cliente c
            ON p.id = c.id
        """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Cliente cliente = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("telefone")
                );

                clientes.add(cliente);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return clientes;
    }

    public void atualizar(Cliente cliente) {

        String sqlPessoa =
                "UPDATE pessoa SET nome = ? WHERE id = ?";

        String sqlCliente =
                "UPDATE cliente SET telefone = ? WHERE id = ?";

        try (
                Connection conn = ConnectionFactory.getConnection()
        ) {

            PreparedStatement stmtPessoa =
                    conn.prepareStatement(sqlPessoa);

            stmtPessoa.setString(1, cliente.getNome());
            stmtPessoa.setInt(2, cliente.getId());

            stmtPessoa.executeUpdate();

            PreparedStatement stmtCliente =
                    conn.prepareStatement(sqlCliente);

            stmtCliente.setString(1, cliente.getTelefone());
            stmtCliente.setInt(2, cliente.getId());

            stmtCliente.executeUpdate();

            System.out.println("Cliente atualizado!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deletar(Integer id) {

        String sqlCliente =
                "DELETE FROM cliente WHERE id = ?";

        String sqlPessoa =
                "DELETE FROM pessoa WHERE id = ?";

        try (
                Connection conn = ConnectionFactory.getConnection()
        ) {

            PreparedStatement stmtCliente =
                    conn.prepareStatement(sqlCliente);

            stmtCliente.setInt(1, id);

            stmtCliente.executeUpdate();

            PreparedStatement stmtPessoa =
                    conn.prepareStatement(sqlPessoa);

            stmtPessoa.setInt(1, id);

            stmtPessoa.executeUpdate();

            System.out.println("Cliente removido!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}