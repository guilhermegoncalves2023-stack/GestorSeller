package com.company.gestor_seller.views;

import com.mycompany.gestor_seller.conexaosql.DatabaseConnection;
import com.mycompany.gestor_seller.controller.CtrlVenda;
import com.mycompany.gestor_seller.controller.DataFetcher;
import com.mycompany.gestor_seller.controller.ResultSetTableModel;
import com.mycompany.gestor_seller.model.Venda;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class VendaGUI extends javax.swing.JFrame {

    public VendaGUI() {
        initComponents();
        try {
            updateTable();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void updateTable() throws SQLException {
        ResultSet rs = DataFetcher.getDataVenda();
        jTable1.setModel(new ResultSetTableModel(rs));
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        venda = new javax.swing.JLabel();
        id_usuario = new javax.swing.JLabel();
        id_produto = new javax.swing.JLabel();
        quantidade = new javax.swing.JLabel();
        cx_idUsuario = new javax.swing.JTextField();
        cx_idProduto = new javax.swing.JTextField();
        cx_Quant = new javax.swing.JTextField();
        bt_vender = new javax.swing.JButton();
        bt_excluit = new javax.swing.JButton();
        bt_pesquisar = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        idVenda = new javax.swing.JLabel();
        cx_idVenda = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        venda.setFont(new java.awt.Font("Segoe UI Black", 2, 18));
        venda.setText("VENDA");

        id_usuario.setText("ID DO VENDEDOR :");
        id_produto.setText("ID DO PRODUTO :");
        quantidade.setText("QUANTIDADE :");

        bt_vender.setText("VENDER");
        bt_vender.addActionListener(evt -> bt_venderActionPerformed(evt));

        bt_excluit.setText("EXCLUIR");
        bt_excluit.addActionListener(evt -> bt_excluitActionPerformed(evt));

        bt_pesquisar.setText("PESQUISAR");
        bt_pesquisar.addActionListener(evt -> bt_pesquisarActionPerformed(evt));

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 3, 10));
        jLabel5.setForeground(new java.awt.Color(255, 0, 0));
        jLabel5.setText("PARA PESQUISAR OU EXCLUIR INSERIR O CÓDIGO DE VENDA");

        idVenda.setText("ID VENDA :");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "ID VENDA", "PRODUTO", "VENDEDOR", "QUANTIDADE", "DATA" }
        ));
        jScrollPane1.setViewportView(jTable1);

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
                    .addComponent(venda)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(id_usuario)
                            .addComponent(id_produto)
                            .addComponent(quantidade))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cx_idUsuario)
                            .addComponent(cx_idProduto)
                            .addComponent(cx_Quant, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)))
                    .addComponent(bt_vender, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(idVenda)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cx_idVenda, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(bt_pesquisar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bt_excluit))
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
                        .addComponent(venda)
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
                            .addComponent(quantidade)
                            .addComponent(cx_Quant, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(bt_vender)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(idVenda)
                            .addComponent(cx_idVenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(bt_pesquisar)
                            .addComponent(bt_excluit))
                        .addGap(0, 20, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton2)
                .addContainerGap())
        );

        pack();
    }

    private void bt_venderActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int idu = Integer.parseInt(cx_idUsuario.getText().trim());
            int idp = Integer.parseInt(cx_idProduto.getText().trim());
            int q = Integer.parseInt(cx_Quant.getText().trim());

            Venda v = new Venda(q, idu, idp);
            Connection conn = DatabaseConnection.getConnection();
            CtrlVenda cv = new CtrlVenda(conn);
            cv.registrarVenda(v);
            JOptionPane.showMessageDialog(this, "Venda registrada com sucesso!");
            updateTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao registrar venda: " + ex.getMessage());
        }
    }

    private void bt_pesquisarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int idv = Integer.parseInt(cx_idVenda.getText().trim());
            Connection conn = DatabaseConnection.getConnection();
            CtrlVenda cv = new CtrlVenda(conn);
            Venda v = cv.getVenda(idv);
            if (v != null) {
                cx_idUsuario.setText(String.valueOf(v.getIdusuario()));
                cx_idProduto.setText(String.valueOf(v.getIdproduto()));
                cx_Quant.setText(String.valueOf(v.getQuantidade()));
            } else {
                JOptionPane.showMessageDialog(this, "Venda não encontrada.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao pesquisar: " + ex.getMessage());
        }
    }

    private void bt_excluitActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int idv = Integer.parseInt(cx_idVenda.getText().trim());
            Connection conn = DatabaseConnection.getConnection();
            CtrlVenda cv = new CtrlVenda(conn);
            cv.excluirVenda(idv);
            JOptionPane.showMessageDialog(this, "Venda excluída com sucesso!");
            updateTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage());
        }
    }

    private javax.swing.JButton bt_excluit;
    private javax.swing.JButton bt_pesquisar;
    private javax.swing.JButton bt_vender;
    private javax.swing.JTextField cx_Quant;
    private javax.swing.JTextField cx_idProduto;
    private javax.swing.JTextField cx_idUsuario;
    private javax.swing.JTextField cx_idVenda;
    private javax.swing.JLabel idVenda;
    private javax.swing.JLabel id_produto;
    private javax.swing.JLabel id_usuario;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel quantidade;
    private javax.swing.JLabel venda;
}
