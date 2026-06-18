package com.company.gestor_seller.views;

import com.mycompany.gestor_seller.conexaosql.DatabaseConnection;
import com.mycompany.gestor_seller.controller.CtrlCompra;
import com.mycompany.gestor_seller.controller.DataFetcher;
import com.mycompany.gestor_seller.controller.ResultSetTableModel;
import com.mycompany.gestor_seller.model.Compra;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class CompraGUI extends javax.swing.JFrame {

    public CompraGUI() {
        initComponents();
        try {
            updateTable();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void updateTable() throws SQLException {
        ResultSet rs = DataFetcher.getDataCompra();
        jTable1.setModel(new ResultSetTableModel(rs));
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        compra = new javax.swing.JLabel();
        id_usuario = new javax.swing.JLabel();
        id_produto = new javax.swing.JLabel();
        quantidde_Venda = new javax.swing.JLabel();
        cx_idUsuario = new javax.swing.JTextField();
        cx_idProduto = new javax.swing.JTextField();
        cx_idQuant = new javax.swing.JTextField();
        bt_compra = new javax.swing.JButton();
        bt_excluit = new javax.swing.JButton();
        bt_pesqusar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cx_idCompra = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        compra.setFont(new java.awt.Font("Segoe UI Black", 2, 18));
        compra.setText("COMPRA");

        id_usuario.setText("ID DO VENDEDOR :");
        id_produto.setText("ID DO PRODUTO :");
        quantidde_Venda.setText("QUANTIDADE :");

        bt_compra.setText("COMPRAR");
        bt_compra.addActionListener(evt -> bt_compraActionPerformed(evt));

        bt_excluit.setText("EXCLUIR");
        bt_excluit.addActionListener(evt -> bt_excluitActionPerformed(evt));

        bt_pesqusar.setText("PESQUISAR");
        bt_pesqusar.addActionListener(evt -> bt_pesqusarActionPerformed(evt));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "ID COMPRA", "PRODUTO", "VENDEDOR", "QUANTIDADE", "DATA" }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 3, 10));
        jLabel1.setForeground(new java.awt.Color(255, 0, 51));
        jLabel1.setText("PARA PESQUISAR O EXCLUIR, INSIRA O CÓDIGO DA COMPRA");

        jLabel2.setText("ID COMPRA :");

        jButton1.setText("MENU");
        jButton1.addActionListener(evt -> {
            new Menu().setVisible(true);
            dispose();
        });

        jButton2.setText("Atualizar Tabela");
        jButton2.addActionListener(evt -> {
            try { updateTable(); } catch (SQLException e) { e.printStackTrace(); }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(compra)
                    .addComponent(jLabel1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(bt_pesqusar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bt_excluit))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cx_idCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(bt_compra, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(id_usuario)
                            .addComponent(id_produto)
                            .addComponent(quantidde_Venda))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cx_idUsuario)
                            .addComponent(cx_idProduto)
                            .addComponent(cx_idQuant, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)))
                    .addComponent(jButton1))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton2)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(compra)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(id_usuario)
                            .addComponent(cx_idUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(id_produto)
                            .addComponent(cx_idProduto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(quantidde_Venda)
                            .addComponent(cx_idQuant, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(bt_compra)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(cx_idCompra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(bt_pesqusar)
                            .addComponent(bt_excluit))
                        .addGap(0, 20, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton2)
                .addContainerGap())
        );

        pack();
    }

    private void bt_compraActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int idu = Integer.parseInt(cx_idUsuario.getText().trim());
            int idp = Integer.parseInt(cx_idProduto.getText().trim());
            int q = Integer.parseInt(cx_idQuant.getText().trim());

            Compra c = new Compra(q, idu, idp);
            Connection conn = DatabaseConnection.getConnection();
            CtrlCompra cc = new CtrlCompra(conn);
            cc.registrarCompra(c);
            JOptionPane.showMessageDialog(this, "Compra registrada com sucesso!");
            updateTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao registrar compra: " + ex.getMessage());
        }
    }

    private void bt_excluitActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int idc = Integer.parseInt(cx_idCompra.getText().trim());
            Connection conn = DatabaseConnection.getConnection();
            CtrlCompra cc = new CtrlCompra(conn);
            cc.excluirCompra(idc);
            JOptionPane.showMessageDialog(this, "Compra excluída com sucesso!");
            updateTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage());
        }
    }

    private void bt_pesqusarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int idc = Integer.parseInt(cx_idCompra.getText().trim());
            Connection conn = DatabaseConnection.getConnection();
            CtrlCompra cc = new CtrlCompra(conn);
            Compra c = cc.getCompra(idc);
            if (c != null) {
                cx_idUsuario.setText(String.valueOf(c.getIdusuario()));
                cx_idProduto.setText(String.valueOf(c.getIdproduto()));
                cx_idQuant.setText(String.valueOf(c.getQuantidade()));
            } else {
                JOptionPane.showMessageDialog(this, "Compra não encontrada.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao pesquisar: " + ex.getMessage());
        }
    }

    private javax.swing.JButton bt_compra;
    private javax.swing.JButton bt_excluit;
    private javax.swing.JButton bt_pesqusar;
    private javax.swing.JLabel compra;
    private javax.swing.JTextField cx_idCompra;
    private javax.swing.JTextField cx_idProduto;
    private javax.swing.JTextField cx_idQuant;
    private javax.swing.JTextField cx_idUsuario;
    private javax.swing.JLabel id_produto;
    private javax.swing.JLabel id_usuario;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel quantidde_Venda;
}
