package br.com.kasp.dao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import br.com.kasp.domain.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;



public class ClienteDAO implements IClienteDAO {

    private static final Logger logger = LoggerFactory.getLogger(ClienteDAO.class);

    @Override
    public Integer cadastrar(Cliente cliente) throws Exception {
        if (cliente.getCpf() == null) {
            throw new IllegalArgumentException("CPF não pode ser nulo!");
        }

        Connection connection = null;
        PreparedStatement stm = null;

        try {
            connection = ConnectionFactory.getConnection();
            String sql = "INSERT INTO tb_cliente (codigo, nome, cpf, telefone, endereco, numero) VALUES (?, ?, ?, ?, ?, ?)";
            stm = connection.prepareStatement(sql);
            stm.setLong(1, cliente.getCodigo());
            stm.setString(2, cliente.getNome());
            stm.setString(3, cliente.getCpf());
            stm.setString(4, cliente.getTelefone());
            stm.setString(5, cliente.getEndereco());
            stm.setInt(6, cliente.getNumero());

            return stm.executeUpdate();

        } catch (SQLException e) {
            logger.error("Erro ao cadastrar cliente: {}", e.getMessage());
            throw new Exception("Erro ao cadastrar cliente.", e);
        } finally {
            close(connection, stm, null);
        }
    }

    @Override
    public Cliente buscar(Long codigo) {
        Connection connection = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            connection = ConnectionFactory.getConnection();
            String sql = "SELECT * FROM tb_cliente WHERE codigo = ?";
            stmt = connection.prepareStatement(sql);
            stmt.setLong(1, codigo);
            rs = stmt.executeQuery();

            if (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setId(rs.getLong("id"));
                cliente.setCodigo(rs.getLong("codigo"));
                cliente.setNome(rs.getString("nome"));
                cliente.setCpf(rs.getString("cpf"));
                cliente.setTelefone(rs.getString("telefone"));
                cliente.setEndereco(rs.getString("endereco"));
                cliente.setNumero(rs.getInt("numero"));
                return cliente;
            }

        } catch (SQLException e) {
            logger.error("Erro ao buscar cliente com codigo {}", codigo, e);
        } finally {
            close(connection, stmt, rs);
        }

        return null;
    }

    @Override
    public List<Cliente> buscarTodos() throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        List<Cliente> clientes = new ArrayList<>();

        try {
            connection = ConnectionFactory.getConnection();
            stm = connection.prepareStatement("SELECT * FROM tb_cliente");
            rs = stm.executeQuery();

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setId(rs.getLong("id"));
                c.setCodigo(rs.getLong("codigo"));
                c.setNome(rs.getString("nome"));
                c.setCpf(rs.getString("cpf"));
                c.setTelefone(rs.getString("telefone"));
                c.setEndereco(rs.getString("endereco"));
                c.setNumero(rs.getInt("numero"));
                clientes.add(c);
            }

        } catch (SQLException e) {
            logger.error("Erro ao buscar todos os clientes: {}", e.getMessage());
            throw new Exception("Erro ao buscar todos os clientes.", e);
        } finally {
            close(connection, stm, rs);
        }

        return clientes;
    }

    @Override
    public Integer excluir(Cliente cliente) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;

        try {
            connection = ConnectionFactory.getConnection();
            stm = connection.prepareStatement("DELETE FROM tb_cliente WHERE codigo = ?");
            stm.setLong(1, cliente.getCodigo());
            return stm.executeUpdate();

        } catch (SQLException e) {
            logger.error("Erro ao excluir cliente: {}", e.getMessage());
            throw new Exception("Erro ao excluir cliente.", e);
        } finally {
            close(connection, stm, null);
        }
    }

    @Override
    public Integer atualizar(Cliente cliente) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;

        try {
            connection = ConnectionFactory.getConnection();
            String sql = "UPDATE tb_cliente SET codigo=?, nome=?, cpf=?, telefone=?, endereco=?, numero=? WHERE id=?";
            stm = connection.prepareStatement(sql);
            stm.setLong(1, cliente.getCodigo());
            stm.setString(2, cliente.getNome());
            stm.setString(3, cliente.getCpf());
            stm.setString(4, cliente.getTelefone());
            stm.setString(5, cliente.getEndereco());
            stm.setInt(6, cliente.getNumero());
            stm.setLong(7, cliente.getId());

            return stm.executeUpdate();

        } catch (SQLException e) {
            logger.error("Erro ao atualizar cliente: {}", e.getMessage());
            throw new Exception("Erro ao atualizar cliente.", e);
        } finally {
            close(connection, stm, null);
        }
    }

    private void close(Connection c, PreparedStatement s, ResultSet r) {
        try {
            if (r != null) r.close();
            if (s != null) s.close();
            if (c != null) c.close();
        } catch (SQLException e) {
            logger.warn("Erro ao fechar conexão: {}", e.getMessage());
        }
    }
}