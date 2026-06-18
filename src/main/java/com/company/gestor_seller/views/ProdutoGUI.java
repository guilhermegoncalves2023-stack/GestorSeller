package com.company.gestor_seller.views;

import com.mycompany.gestor_seller.conexaosql.DatabaseConnection;
import com.mycompany.gestor_seller.controller.CtrlProduto;
import com.mycompany.gestor_seller.controller.DataFetcher;
import com.mycompany.gestor_seller.controller.ResultSetTableModel;
import com.mycompany.gestor_seller.model.Produto;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ProdutoGUI extends javax.swing.JFrame {

    public ProdutoGUI() {
        initComponents();
        try {
            updateTable();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void updateTable() throws SQLException {
        ResultSet rs = DataFetcher.getDataProduto();
        jTable1.setModel(new ResultSetTableModel(rs));
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        produto = new javax.swing.JLabel();
        cod_produto = new javax.swing.JLabel();
        tipo = new javax.swing.JLabel();
        vl_venda = new javax.swing.JLabel();
        vl_compra = new javax.swing.JLabel();
        nome = new javax.swing.JLabel();
        cx_cod_prod = new javax.swing.JTextField();
        cx_tipo = new javax.swing.JTextField();
        cx_nome = new javax.swing.JTextField();
        cx_vlCompra = new javax.swing.JTextField();
        cx_vlVenda = new javax.swing.JTextField();
        bt_cad = new javax.swing.JButton();
        bt_excluir = new javax.swing.JButton();
        bt_pesquisar = new javax.swing.JButton();
        quantidade_est = new javax.swing.JLabel();
        cx_qtaEstoque = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        produto.setFont(new java.awt.Font("Segoe UI Black", 2, 18));
        produto.setText("PRODUTO");

        cod_produto.setText("ID DO PRODUTO :");

        tipo.setText("TIPO :");

        vl_venda.setText("VALOR DE VENDA :");

        vl_compra.setText("VALOR DE COMPRA :");

        nome.setText("NOME :");

        bt_cad.setText("CADASTRAR");
        bt_cad.addActionListener(evt -> bt_cadActionPerformed(evt));

        bt_excluir.setText("EXCLUIR");
        bt_excluir.addActionListener(evt -> bt_excluirActionPerformed(evt));

        bt_pesquisar.setText("PESQUISAR");
        bt_pesquisar.addActionListener(evt -> bt_pesquisarActionPerformed(evt));

        quantidade_est.setText("QUANTIDADE :");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 10));
        jLabel2.setForeground(new java.awt.Color(255, 0, 0));
        jLabel2.setText("OBS: O ID do produto pode ter qualquer número de dígitos.");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "ID Produto", "Nome", "Quantidade", "Valor Venda", "Valor Compra", "Tipo" }
        ));
        jScrollPane1.setViewportView(jTable1);

        jButton1.setText("VOLTAR");
        jButton1.addActionListener(evt -> {
            new Menu().setVisible(true);
            dispose();
        });

        jButton2.setText("Atualizar tabela");
        jButton2.addActionListener(evt -> {
            try { updateTable(); } catch (SQLException e) { e.printStackTrace(); }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(produto)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(nome)
                            .addComponent(cod_produto)
                            .addComponent(tipo)
                            .addComponent(vl_compra)
                            .addComponent(vl_venda)
                            .addComponent(quantidade_est))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cx_cod_prod)
                            .addComponent(cx_nome)
                            .addComponent(cx_tipo)
                            .addComponent(cx_vlCompra)
                            .addComponent(cx_vlVenda)
                            .addComponent(cx_qtaEstoque, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)))
                    .addComponent(jLabel2)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(bt_cad)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bt_excluir)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bt_pesquisar))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton2)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(produto)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cod_produto)
                            .addComponent(cx_cod_prod, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(nome)
                            .addComponent(cx_nome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tipo)
                            .addComponent(cx_tipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(vl_compra)
                            .addComponent(cx_vlCompra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(vl_venda)
                            .addComponent(cx_vlVenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(quantidade_est)
                            .addComponent(cx_qtaEstoque, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(bt_cad)
                            .addComponent(bt_excluir)
                            .addComponent(bt_pesquisar))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1)
                            .addComponent(jButton2))))
                .addContainerGap())
        );

        pack();
    }

    private void bt_cadActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int id = Integer.parseInt(cx_cod_prod.getText().trim());
            String n = cx_nome.getText();
            String t = cx_tipo.getText();
            float vc = Float.parseFloat(cx_vlCompra.getText().trim());
            float vv = Float.parseFloat(cx_vlVenda.getText().trim());
            int q = Integer.parseInt(cx_qtaEstoque.getText().trim());

            Produto p = new Produto(id, n, t, vc, vv, q);
            Connection conn = DatabaseConnection.getConnection();
            CtrlProduto cp = new CtrlProduto(conn);
            cp.addProduto(p);
            JOptionPane.showMessageDialog(this, "Produto cadastrado com sucesso!");
            updateTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar: " + ex.getMessage());
        }
    }

    private void bt_excluirActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int id = Integer.parseInt(cx_cod_prod.getText().trim());
            Connection conn = DatabaseConnection.getConnection();
            CtrlProduto cp = new CtrlProduto(conn);
            cp.deleteProduto(id);
            JOptionPane.showMessageDialog(this, "Produto excluído com sucesso!");
            updateTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage());
        }
    }

    private void bt_pesquisarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int id = Integer.parseInt(cx_cod_prod.getText().trim());
            Connection conn = DatabaseConnection.getConnection();
            CtrlProduto cp = new CtrlProduto(conn);
            Produto p = cp.getProduto(id);
            if (p != null) {
                cx_nome.setText(p.getNome());
                cx_tipo.setText(p.getTipo());
                cx_vlCompra.setText(String.valueOf(p.getValor_compra()));
                cx_vlVenda.setText(String.valueOf(p.getValor_venda()));
                cx_qtaEstoque.setText(String.valueOf(p.getQuantidade_estoque()));
            } else {
                JOptionPane.showMessageDialog(this, "Produto não encontrado.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao pesquisar: " + ex.getMessage());
        }
    }

    private javax.swing.JButton bt_cad;
    private javax.swing.JButton bt_excluir;
    private javax.swing.JButton bt_pesquisar;
    private javax.swing.JLabel cod_produto;
    private javax.swing.JTextField cx_cod_prod;
    private javax.swing.JTextField cx_nome;
    private javax.swing.JTextField cx_qtaEstoque;
    private javax.swing.JTextField cx_tipo;
    private javax.swing.JTextField cx_vlCompra;
    private javax.swing.JTextField cx_vlVenda;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel nome;
    private javax.swing.JLabel produto;
    private javax.swing.JLabel quantidade_est;
    private javax.swing.JLabel tipo;
    private javax.swing.JLabel vl_compra;
    private javax.swing.JLabel vl_venda;
}
