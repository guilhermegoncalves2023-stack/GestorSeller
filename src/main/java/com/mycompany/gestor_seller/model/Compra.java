/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestor_seller.model;

/**
 *
 * @author João Paulo Gonçalves Barros e Guilherme Baldo Gonçalves
 */
public class Compra {
    
    private int idCompra;
    private int quantidade;
    private int idusuario;
    private int idproduto;

    public Compra(int idCompra, int quantidade, int idusuario, int idproduto) {
        this.idCompra = idCompra;
        this.quantidade = quantidade;
        this.idusuario = idusuario;
        this.idproduto = idproduto;
    }
    
    public Compra(int quantidade, int idusuario, int idproduto) {
        this.idCompra = idCompra;
        this.quantidade = quantidade;
        this.idusuario = idusuario;
        this.idproduto = idproduto;
    }
    
    public Compra() {
        this.idCompra = 0;
        this.quantidade = 0;
        this.idusuario = 0;
        this.idproduto = 0;
    }

    public Compra(Venda comra) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    

    public int getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(int idCompra) {
        this.idCompra = idCompra;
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
    
}
