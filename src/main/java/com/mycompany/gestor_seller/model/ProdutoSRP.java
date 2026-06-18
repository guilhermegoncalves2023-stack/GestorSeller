package com.mycompany.gestor_seller.model;

/**
 * Representa a entidade Produto no sistema Gestor Seller.
 * Seguindo o Princípio de Responsabilidade Única (SRP), esta classe tem o único
 * propósito de encapsular os dados de um produto e garantir sua integridade básica.
 * 
 * @author João Paulo Gonçalves Barros e Guilherme Baldo Gonçalves
 */
public class ProdutoSRP {
    private int idproduto;
    private String nome;
    private String tipo; 
    private float valorCompra;
    private float valorVenda; 
    private int quantidadeEstoque;

    // Construtor padrão
    public ProdutoSRP() {}

    // Construtor completo
    public ProdutoSRP(int idproduto, String nome, String tipo, float valorCompra, float valorVenda, int quantidadeEstoque) {
        this.idproduto = idproduto;
        this.nome = nome;
        this.tipo = tipo;
        this.valorCompra = valorCompra;
        this.valorVenda = valorVenda;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    // Getters e Setters (Responsabilidade: Acesso aos dados)
    
    public int getIdproduto() { return idproduto; }
    public void setIdproduto(int idproduto) { this.idproduto = idproduto; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public float getValorCompra() { return valorCompra; }
    public void setValorCompra(float valorCompra) { this.valorCompra = valorCompra; }

    public float getValorVenda() { return valorVenda; }
    public void setValorVenda(float valorVenda) { this.valorVenda = valorVenda; }

    public int getQuantidadeEstoque() { return quantidadeEstoque; }
    public void setQuantidadeEstoque(int quantidadeEstoque) { this.quantidadeEstoque = quantidadeEstoque; }

    /**
     * Calcula a margem de lucro bruta do produto.
     * (Lógica de negócio simples intrínseca ao dado)
     */
    public float calcularMargemLucro() {
        return valorVenda - valorCompra;
    }
}
