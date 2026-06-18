package com.mycompany.gestor_seller.controller;

import com.mycompany.gestor_seller.model.Compra;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CtrlCompra {
    private final Connection connection;

    public CtrlCompra(Connection connection) {
        this.connection = connection;
    }

    public void registrarCompra(Compra compra) throws SQLException {
        // Validar se produto existe
        String checkProd = "SELECT 1 FROM produto WHERE idproduto = ?";
        try (PreparedStatement stmt = connection.prepareStatement(checkProd)) {
            stmt.setInt(1, compra.getIdproduto());
            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) throw new SQLException("Produto ID " + compra.getIdproduto() + " não encontrado.");
            }
        }

        // Validar se vendedor existe
        String checkUser = "SELECT 1 FROM usuario WHERE idusuario = ?";
        try (PreparedStatement stmt = connection.prepareStatement(checkUser)) {
            stmt.setInt(1, compra.getIdusuario());
            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) throw new SQLException("Vendedor ID " + compra.getIdusuario() + " não encontrado.");
            }
        }

        connection.setAutoCommit(false);
        try {
            String updateEstoque = "UPDATE produto SET quantidade_estoque = quantidade_estoque + ? WHERE idproduto = ?";
            try (PreparedStatement stmt = connection.prepareStatement(updateEstoque)) {
                stmt.setInt(1, compra.getQuantidade());
                stmt.setInt(2, compra.getIdproduto());
                stmt.executeUpdate();
            }

            String insertCompra = "INSERT INTO compra (idproduto, idusuario, quantidade) VALUES (?, ?, ?)";
            try (PreparedStatement stmt = connection.prepareStatement(insertCompra)) {
                stmt.setInt(1, compra.getIdproduto());
                stmt.setInt(2, compra.getIdusuario());
                stmt.setInt(3, compra.getQuantidade());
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

    public void excluirCompra(int idcompra) throws SQLException {
        Compra c = getCompra(idcompra);
        if (c == null) throw new SQLException("Compra não encontrada.");

        connection.setAutoCommit(false);
        try {
            String updateEstoque = "UPDATE produto SET quantidade_estoque = quantidade_estoque - ? WHERE idproduto = ?";
            try (PreparedStatement stmt = connection.prepareStatement(updateEstoque)) {
                stmt.setInt(1, c.getQuantidade());
                stmt.setInt(2, c.getIdproduto());
                stmt.executeUpdate();
            }

            String deleteCompra = "DELETE FROM compra WHERE idcompra = ?";
            try (PreparedStatement stmt = connection.prepareStatement(deleteCompra)) {
                stmt.setInt(1, idcompra);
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

    public Compra getCompra(int idcompra) throws SQLException {
        String query = "SELECT * FROM compra WHERE idcompra = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, idcompra);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Compra(rs.getInt("idcompra"), rs.getInt("quantidade"), rs.getInt("idusuario"), rs.getInt("idproduto"));
                }
            }
        }
        return null;
    }
}
