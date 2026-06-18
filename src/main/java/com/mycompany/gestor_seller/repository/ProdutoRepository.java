package com.mycompany.gestor_seller.repository;

import com.mycompany.gestor_seller.model.ProdutoSRP;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Responsável exclusivamente pela persistência de dados da classe Produto no banco de dados.
 * Ao separar esta lógica da classe de modelo ProdutoSRP, cumprimos o SRP.
 * 
 * @author João Paulo Gonçalves Barros e Guilherme Baldo Gonçalves
 */
public class ProdutoRepository {
    
    private final Connection connection;

    public ProdutoRepository(Connection connection) {
        this.connection = connection;
    }

    /**
     * Salva um produto no banco de dados.
     * Responsabilidade: Comunicação com o BD.
     */
    public void salvar(ProdutoSRP produto) throws SQLException {
        String sql = "INSERT INTO produto (idproduto, nome, tipo, valor_compra, valor_venda, quantidade_estoque) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, produto.getIdproduto());
            stmt.setString(2, produto.getNome());
            stmt.setString(3, produto.getTipo());
            stmt.setFloat(4, produto.getValorCompra());
            stmt.setFloat(5, produto.getValorVenda());
            stmt.setInt(6, produto.getQuantidadeEstoque());
            stmt.executeUpdate();
        }
    }

    /**
     * Remove um produto do banco de dados.
     */
    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM produto WHERE idproduto = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
