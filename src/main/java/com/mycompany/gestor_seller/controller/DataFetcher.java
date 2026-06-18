package com.mycompany.gestor_seller.controller;

import com.mycompany.gestor_seller.conexaosql.DatabaseConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DataFetcher {
    
    public static ResultSet getDataCompra() throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        Statement statement = connection.createStatement();
        // Join para mostrar nomes em vez de apenas IDs
        String query = "SELECT c.idcompra AS 'ID Compra', p.nome AS 'Produto', u.nome AS 'Vendedor', c.quantidade AS 'Qtd', c.data_compra AS 'Data' " +
                       "FROM compra c " +
                       "JOIN produto p ON c.idproduto = p.idproduto " +
                       "JOIN usuario u ON c.idusuario = u.idusuario";
        return statement.executeQuery(query);
    }
    
    public static ResultSet getDataVenda() throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        Statement statement = connection.createStatement();
        // Join para mostrar nomes em vez de apenas IDs
        String query = "SELECT v.idvenda AS 'ID Venda', p.nome AS 'Produto', u.nome AS 'Vendedor', v.quantidade AS 'Qtd', v.data_venda AS 'Data' " +
                       "FROM venda v " +
                       "JOIN produto p ON v.idproduto = p.idproduto " +
                       "JOIN usuario u ON v.idusuario = u.idusuario";
        return statement.executeQuery(query);
    }
    
    public static ResultSet getDataUsuario() throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        Statement statement = connection.createStatement();
        // Incluindo senha como solicitado
        String query = "SELECT idusuario AS 'ID', nome AS 'Nome', usuario AS 'Usuário', cpf AS 'CPF', senha AS 'Senha' FROM usuario";
        return statement.executeQuery(query);
    }
    
    public static ResultSet getDataProduto() throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        Statement statement = connection.createStatement();
        String query = "SELECT idproduto AS 'ID Produto', nome AS 'Nome', quantidade_estoque AS 'Qtd Estoque', valor_venda AS 'Preço Venda', valor_compra AS 'Preço Compra', tipo AS 'Tipo' FROM produto";
        return statement.executeQuery(query);
    }
}
