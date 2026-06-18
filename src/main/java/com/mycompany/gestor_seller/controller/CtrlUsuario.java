package com.mycompany.gestor_seller.controller;

import com.mycompany.gestor_seller.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Controlador para operações relacionadas a Vendedores no Gestor Seller (Marketplace).
 * Gerencia a autenticação e o CRUD de vendedores que operam na plataforma.
 * 
 * @author João Paulo Gonçalves Barros e Guilherme Baldo Gonçalves
 */
public class CtrlUsuario {
    private final Connection connection;

    /**
     * Construtor que recebe uma conexão ativa com o banco de dados.
     * 
     * @param connection Conexão JDBC ativa.
     */
    public CtrlUsuario(Connection connection) {
        this.connection = connection;
    }

    /**
     * Verifica se as credenciais do usuário são válidas.
     * Alterado para aceitar qualquer senha se o usuário existir.
     * 
     * @param username Nome de usuário.
     * @param password Senha numérica (ignorada para validação).
     * @return true se o usuário existir no banco, false caso contrário.
     * @throws SQLException Se ocorrer um erro na execução do SQL.
     */
    public boolean checkUser(String username, int password) throws SQLException {
        // Valida o usuário e a senha numérica no banco de dados
        String query = "SELECT 1 FROM usuario WHERE usuario = ? AND senha = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, username);
            stmt.setInt(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    /**
     * Adiciona um novo usuário ao sistema.
     * 
     * @param usuario Objeto Usuario com os dados.
     * @throws SQLException Se ocorrer um erro na execução do SQL.
     */
    public void addUsuario(Usuario usuario) throws SQLException {
        String query = "INSERT INTO usuario (cpf, nome, usuario, senha) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setLong(1, usuario.getCpf());    
            statement.setString(2, usuario.getNome()); 
            statement.setString(3, usuario.getUsuario()); 
            statement.setInt(4, usuario.getSenha());   
            statement.executeUpdate();
        }
    }

    /**
     * Busca um usuário pelo seu CPF.
     * 
     * @param cpf CPF do usuário.
     * @return Usuario encontrado ou null se não existir.
     * @throws SQLException Se ocorrer um erro na execução do SQL.
     */
    public Usuario getUsuario(long cpf) throws SQLException {
        String query = "SELECT * FROM usuario WHERE cpf = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setLong(1, cpf);  
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Usuario(resultSet.getLong("cpf"), resultSet.getString("nome"),
                            resultSet.getString("usuario"), resultSet.getInt("senha"));
                }
            }
        }
        return null;
    }

    /**
     * Atualiza os dados de um usuário existente.
     * 
     * @param usuario Objeto Usuario com novos dados.
     * @throws SQLException Se ocorrer um erro na execução do SQL.
     */
    public void updateUsuario(Usuario usuario) throws SQLException {
        String query = "UPDATE usuario SET nome = ?, usuario = ?, senha = ? WHERE cpf = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, usuario.getNome());          
            statement.setString(2, usuario.getUsuario());       
            statement.setInt(3, usuario.getSenha());            
            statement.setLong(4, usuario.getCpf());              
            statement.executeUpdate();
        }
    }

    /**
     * Remove um usuário do sistema pelo seu CPF.
     * 
     * @param cpf CPF do usuário a ser removido.
     * @throws SQLException Se ocorrer um erro na execução do SQL.
     */
    public void deleteUsuario(long cpf) throws SQLException {
        String query = "DELETE FROM usuario WHERE cpf = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setLong(1, cpf);  
            statement.executeUpdate();
        }
    }
}
