package com.company.gestor_seller.views;

import com.mycompany.gestor_seller.conexaosql.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * Tela de login para configurar as credenciais do Banco de Dados.
 */
public class LoginBD extends javax.swing.JFrame {

    public LoginBD() {
        initComponents();
        this.setLocationRelativeTo(null); // Centraliza a tela
    }

    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        cx_usuario = new javax.swing.JTextField();
        cx_senha = new javax.swing.JPasswordField();
        bt_conectar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        cx_url = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Gestor Seller - Conexão BD");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); 
        jLabel1.setText("Configuração de Banco de Dados");

        jLabel2.setText("Usuário MySQL:");
        jLabel3.setText("Senha MySQL:");

        cx_usuario.setText("root");

        bt_conectar.setText("Conectar e Iniciar");
        bt_conectar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_conectarActionPerformed(evt);
            }
        });

        jLabel4.setText("URL JDBC:");
        cx_url.setText("jdbc:mysql://localhost:3306/gestor_marketplace");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel4))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cx_usuario)
                                    .addComponent(cx_senha)
                                    .addComponent(cx_url, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(120, 120, 120)
                        .addComponent(bt_conectar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel1)
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cx_url, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cx_usuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cx_senha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addComponent(bt_conectar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        pack();
    }

    private void bt_conectarActionPerformed(java.awt.event.ActionEvent evt) {
        String url = cx_url.getText();
        String user = cx_usuario.getText();
        String password = new String(cx_senha.getPassword());

        // Se a URL contém o banco de dados, tentamos conectar à raiz primeiro para garantir que o banco possa ser criado
        String baseUrl = url;
        if (url.contains("gestor_marketplace")) {
            baseUrl = url.substring(0, url.lastIndexOf("/"));
        }

        // Tenta configurar e conectar
        System.setProperty("db.url", url);
        System.setProperty("db.user", user);
        System.setProperty("db.password", password);

        try {
            // Tenta conectar à URL fornecida (que pode incluir o banco)
            // O DatabaseConnection agora executa o script SQL automaticamente se as tabelas não existirem
            try (Connection conn = DatabaseConnection.getConnection()) {
                if (conn != null) {
                    JOptionPane.showMessageDialog(this, "Conexão e inicialização concluídas com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    new Menu().setVisible(true);
                    this.dispose();
                }
            }
        } catch (SQLException e) {
            // Se falhar porque o banco não existe, tentamos conectar sem o banco para criá-lo
            if (e.getMessage().contains("Unknown database") || e.getMessage().contains("database \"gestor_marketplace\" does not exist")) {
                System.setProperty("db.url", baseUrl);
                try (Connection conn = DatabaseConnection.getConnection()) {
                    // O script SQL no DatabaseConnection contém "CREATE DATABASE IF NOT EXISTS gestor_marketplace"
                    // Mas precisamos garantir que ele use a URL correta depois
                    JOptionPane.showMessageDialog(this, "Banco de dados criado e inicializado!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    System.setProperty("db.url", url); // Restaura a URL original com o banco
                    new Menu().setVisible(true);
                    this.dispose();
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "Erro ao criar banco de dados: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao conectar: " + e.getMessage(), "Erro de Conexão", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new LoginBD().setVisible(true);
        });
    }

    private javax.swing.JButton bt_conectar;
    private javax.swing.JPasswordField cx_senha;
    private javax.swing.JTextField cx_usuario;
    private javax.swing.JTextField cx_url;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
}
