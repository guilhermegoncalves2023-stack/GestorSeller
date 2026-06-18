package com.mycompany.gestor_seller.controller;

import com.mycompany.gestor_seller.model.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Controlador para operações relacionadas a Produtos no Gestor Seller.
 * Gerencia o CRUD de produtos no banco de dados.
 * 
 * @author João Paulo Gonçalves Barros e Guilherme Baldo Gonçalves
 */
public class CtrlProduto {

    private final Connection connection;

    /**
     * Construtor que recebe uma conexão ativa com o banco de dados.
     * 
     * @param connection Conexão JDBC ativa.
     */
    public CtrlProduto(Connection connection) {
        this.connection = connection;
    }
    
    /**
     * Adiciona um novo produto ao banco de dados.
     * 
     * @param produto Objeto Produto contendo os dados a serem inseridos.
     * @throws SQLException Se ocorrer um erro na execução do SQL.
     */
    public void addProduto(Produto produto) throws SQLException {
        String query = "INSERT INTO produto (idproduto, nome, tipo, valor_compra, valor_venda, quantidade_estoque) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, produto.getIdproduto());
            statement.setString(2, produto.getNome());
            statement.setString(3, produto.getTipo());
            statement.setFloat(4, produto.getValor_compra());
            statement.setFloat(5, produto.getValor_venda());
            statement.setInt(6, produto.getQuantidade_estoque());
            statement.executeUpdate();
        }
    }

    /**
     * Busca um produto pelo seu ID.
     * 
     * @param idproduto Código identificador do produto.
     * @return Produto encontrado ou null se não existir.
     * @throws SQLException Se ocorrer um erro na execução do SQL.
     */
    public Produto getProduto(int idproduto) throws SQLException {
        String query = "SELECT * FROM produto WHERE idproduto = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idproduto);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Produto(
                            resultSet.getInt("idproduto"),
                            resultSet.getString("nome"),
                            resultSet.getString("tipo"),
                            resultSet.getFloat("valor_compra"),
                            resultSet.getFloat("valor_venda"),
                            resultSet.getInt("quantidade_estoque")
                    );
                }
            }
        }
        return null;
    }

    /**
     * Atualiza os dados de um produto existente.
     * 
     * @param produto Objeto Produto com os novos dados.
     * @throws SQLException Se ocorrer um erro na execução do SQL.
     */
    public void updateProduto(Produto produto) throws SQLException {
        String query = "UPDATE produto SET nome = ?, tipo = ?, valor_compra = ?, valor_venda = ?, quantidade_estoque = ? WHERE idproduto = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, produto.getNome());
            statement.setString(2, produto.getTipo());
            statement.setFloat(3, produto.getValor_compra());
            statement.setFloat(4, produto.getValor_venda());
            statement.setInt(5, produto.getQuantidade_estoque());
            statement.setInt(6, produto.getIdproduto());
            statement.executeUpdate();
        }
    }

    /**
     * Remove um produto do banco de dados pelo seu ID.
     * 
     * @param idproduto Código identificador do produto.
     * @throws SQLException Se ocorrer um erro na execução do SQL.
     */
    public void deleteProduto(int idproduto) throws SQLException {
        String query = "DELETE FROM produto WHERE idproduto = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idproduto);
            statement.executeUpdate();
        }
    }
}
