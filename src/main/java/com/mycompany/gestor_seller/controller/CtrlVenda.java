package com.mycompany.gestor_seller.controller;

import com.mycompany.gestor_seller.model.Venda;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CtrlVenda {
    private final Connection connection;

    public CtrlVenda(Connection connection) {
        this.connection = connection;
    }

    public void registrarVenda(Venda venda) throws SQLException {
        // Validar se produto existe e tem estoque
        String checkProd = "SELECT quantidade_estoque FROM produto WHERE idproduto = ?";
        try (PreparedStatement stmt = connection.prepareStatement(checkProd)) {
            stmt.setInt(1, venda.getIdproduto());
            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) throw new SQLException("Produto ID " + venda.getIdproduto() + " não encontrado.");
                int estoque = rs.getInt(1);
                if (estoque < venda.getQuantidade()) throw new SQLException("Estoque insuficiente (Disponível: " + estoque + ").");
            }
        }

        // Validar se vendedor existe
        String checkUser = "SELECT 1 FROM usuario WHERE idusuario = ?";
        try (PreparedStatement stmt = connection.prepareStatement(checkUser)) {
            stmt.setInt(1, venda.getIdusuario());
            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) throw new SQLException("Vendedor ID " + venda.getIdusuario() + " não encontrado.");
            }
        }

        connection.setAutoCommit(false);
        try {
            String updateEstoque = "UPDATE produto SET quantidade_estoque = quantidade_estoque - ? WHERE idproduto = ?";
            try (PreparedStatement stmt = connection.prepareStatement(updateEstoque)) {
                stmt.setInt(1, venda.getQuantidade());
                stmt.setInt(2, venda.getIdproduto());
                stmt.executeUpdate();
            }

            String insertVenda = "INSERT INTO venda (idproduto, idusuario, quantidade) VALUES (?, ?, ?)";
            try (PreparedStatement stmt = connection.prepareStatement(insertVenda)) {
                stmt.setInt(1, venda.getIdproduto());
                stmt.setInt(2, venda.getIdusuario());
                stmt.setInt(3, venda.getQuantidade());
                stmt.executeUpdate();
            }
            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public void excluirVenda(int idvenda) throws SQLException {
        Venda v = getVenda(idvenda);
        if (v == null) throw new SQLException("Venda não encontrada.");

        connection.setAutoCommit(false);
        try {
            String updateEstoque = "UPDATE produto SET quantidade_estoque = quantidade_estoque + ? WHERE idproduto = ?";
            try (PreparedStatement stmt = connection.prepareStatement(updateEstoque)) {
                stmt.setInt(1, v.getQuantidade());
                stmt.setInt(2, v.getIdproduto());
                stmt.executeUpdate();
            }

            String deleteVenda = "DELETE FROM venda WHERE idvenda = ?";
            try (PreparedStatement stmt = connection.prepareStatement(deleteVenda)) {
                stmt.setInt(1, idvenda);
                stmt.executeUpdate();
            }
            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public Venda getVenda(int idvenda) throws SQLException {
        String query = "SELECT * FROM venda WHERE idvenda = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, idvenda);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Venda(rs.getInt("idvenda"), rs.getInt("quantidade"), rs.getInt("idusuario"), rs.getInt("idproduto"));
                }
            }
        }
        return null;
    }
}
