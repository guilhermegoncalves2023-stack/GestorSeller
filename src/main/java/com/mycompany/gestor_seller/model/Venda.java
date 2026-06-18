/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestor_seller.model;

/**
 *
 * @author João Paulo Gonçalves Barros e Guilherme Baldo Gonçalves
 */
public class Venda {
    private int quantidade;
    private int idusuario;
    private int idproduto;
    private int idvenda;

    public Venda(int quantidade, int idusuario, int idproduto) {
        this.quantidade = quantidade;
        this.idusuario = idusuario;
        this.idproduto = idproduto;
        this.idvenda = idvenda;
    }
    
    public Venda(int idVenda,int quantidade, int idusuario, int idproduto) {
        this.quantidade = quantidade;
        this.idusuario = idusuario;
        this.idproduto = idproduto;
        this.idvenda = idvenda;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public int getIdusuario() {
        return idusuario;
    }

    public void setIdusuario(int idusuario) {
        this.idusuario = idusuario;
    }

    public int getIdproduto() {
        return idproduto;
    }

    public void setIdproduto(int idproduto) {
        this.idproduto = idproduto;
    }

    public int getIdvenda() {
        return idvenda;
    }

    public void setIdvenda(int idvenda) {
        this.idvenda = idvenda;
    }
    
    
}
