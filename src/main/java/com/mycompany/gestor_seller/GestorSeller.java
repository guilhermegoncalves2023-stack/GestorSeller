package com.mycompany.gestor_seller;

import com.company.gestor_seller.views.Menu;
import com.mycompany.gestor_seller.conexaosql.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * Classe principal de entrada do sistema Gestor Seller (Marketplace).
 * Responsável por testar a conexão inicial e iniciar a interface gráfica diretamente no Menu Principal.
 * 
 * @author João Paulo Gonçalves Barros e Guilherme Baldo Gonçalves
 */
public class GestorSeller {
    
    /**
     * Método main que inicia a aplicação.
     * 
     * @param args Argumentos de linha de comando.
     */
    public static void main(String[] args) {
        // Teste de conexão inicial para logs
        try (Connection connection = DatabaseConnection.getConnection()) {
            if (connection != null) {
                System.out.println("Gestor Seller: Banco de dados conectado com sucesso.");
            }
        } catch (SQLException e) {
            System.err.println("Gestor Seller: Falha crítica na conexão com o banco de dados.");
            System.err.println("Detalhes: " + e.getMessage());
        }
        
        // Inicia a interface gráfica pela tela de Login do Banco de Dados
        java.awt.EventQueue.invokeLater(() -> {
            new com.company.gestor_seller.views.LoginBD().setVisible(true);
        });
    }
}
