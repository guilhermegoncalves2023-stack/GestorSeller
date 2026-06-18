package com.mycompany.gestor_seller.conexaosql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Statement;
import java.sql.ResultSet;

/**
 * Classe utilitária para gerenciar a conexão com o banco de dados MySQL.
 * 
 * @author João Paulo Gonçalves Barros e Guilherme Baldo Gonçalves
 */
public class DatabaseConnection {
    private static boolean initialized = false;

    /**
     * Estabelece uma conexão com o banco de dados utilizando as propriedades do sistema
     * definidas dinamicamente na tela de LoginBD.
     * 
     * @return Connection objeto de conexão ativa.
     * @throws SQLException Se ocorrer um erro ao conectar ou se o driver não for encontrado.
     */
    public static Connection getConnection() throws SQLException {
        String url = System.getProperty("db.url", "jdbc:mysql://localhost:3306/gestor_marketplace");
        String user = System.getProperty("db.user", "root");
        String password = System.getProperty("db.password", "180503");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Erro: Driver JDBC do MySQL não encontrado no classpath.", e);
        }
        
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url, user, password);
            // Executa o script de inicialização do banco de dados apenas na primeira conexão bem-sucedida
            if (!initialized) {
                executeSqlScript(conn, "/create_database_with_data.sql");
                initialized = true;
            }
            return conn;
        } catch (SQLException e) {
            closeConnection(conn);
            // Se o erro for de banco inexistente, passamos adiante para o LoginBD tratar conectando na raiz
            throw e;
        }
    }

    /**
     * Executa um script SQL a partir de um recurso do classpath.
     * @param conn Conexão ativa com o banco de dados.
     * @param scriptPath Caminho para o script SQL no classpath.
     * @throws SQLException Se ocorrer um erro na execução do SQL.
     */
    private static void executeSqlScript(Connection conn, String scriptPath) throws SQLException {
        // Se a conexão for com um banco específico, verifica se as tabelas existem


        System.out.println("Executando script SQL de inicialização...");
        try (InputStream is = DatabaseConnection.class.getResourceAsStream(scriptPath);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            
            StringBuilder sql = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("--")) {
                    continue;
                }
                sql.append(line);
                if (line.endsWith(";")) {
                    try (Statement statement = conn.createStatement()) {
                        System.out.println("Executando SQL: " + sql.toString());
                        statement.execute(sql.toString());
                    }
                    sql.setLength(0); // Limpa o StringBuilder para a próxima instrução
                }
            }
            System.out.println("Script SQL executado com sucesso.");
        } catch (Exception e) {
            System.err.println("Erro ao executar o script SQL: " + e.getMessage());
            throw new SQLException("Erro ao inicializar o banco de dados a partir do script.", e);
        }
    }

    /**
     * Fecha uma conexão aberta de forma segura.
     * 
     * @param conn A conexão a ser fechada.
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar a conexão com o banco de dados: " + e.getMessage());
            }
        }
    }
}
