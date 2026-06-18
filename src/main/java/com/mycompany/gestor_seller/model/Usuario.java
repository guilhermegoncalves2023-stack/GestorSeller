/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestor_seller.model;

/**
 *
 * @author João Paulo Gonçalves Barros e Guilherme Baldo Gonçalves
 */

public class Usuario {
    private long cpf;
    private String nome;
    private String usuario;
    private int senha;

    public Usuario(long cpf, String nome, String usuario, int senha) {
        this.cpf = cpf;
        this.nome = nome;
        this.usuario = usuario;
        this.senha = senha;
    }
    
    public Usuario(){
        this.cpf = 0;
        this.nome = "";
        this.usuario = "";
        this.senha = 1234;
        
    }

    // Getters e Setters
    public long getCpf() {
        return cpf;
    }

    public void setCpf(long cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public int getSenha() {
        return senha;
    }

    public void setSenha(int senha) {
        this.senha = senha;
    }
}

    
    

