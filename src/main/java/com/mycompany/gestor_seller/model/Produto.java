/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestor_seller.model;

/**
 *
 * @author João Paulo Gonçalves Barros e Guilherme Baldo Gonçalves
 */
public class Produto {
    private int  idproduto;
    private String nome;
    private String tipo; 
    private float valor_compra;
    private float valor_venda; 
    private int quantidade_estoque;

    public Produto(int idproduto, String nome, String tipo, float valor_compra, float valor_venda, int quantidade_estoque) {
        this.idproduto = idproduto;
        this.nome = nome;
        this.tipo = tipo;
        this.valor_compra = valor_compra;
        this.valor_venda = valor_venda;
        this.quantidade_estoque = quantidade_estoque;
    }

    public int getIdproduto() {
        return idproduto;
    }

    public void setIdproduto(int idproduto) {
        this.idproduto = idproduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public float getValor_compra() {
        return valor_compra;
    }

    public void setValor_compra(float valor_compra) {
        this.valor_compra = valor_compra;
    }

    public float getValor_venda() {
        return valor_venda;
    }

    public void setValor_venda(float valor_venda) {
        this.valor_venda = valor_venda;
    }

    public int getQuantidade_estoque() {
        return quantidade_estoque;
    }

    public void setQuantidade_estoque(int quantidade_estoque) {
        this.quantidade_estoque = quantidade_estoque;
    }
}
