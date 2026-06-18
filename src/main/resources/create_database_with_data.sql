-- Script de Criação do Banco de Dados para o Sistema Gestor Marketplace
-- Autores: João Paulo Gonçalves Barros e Guilherme Baldo Gonçalves
-- Adaptado por Manus AI para inicialização automática e dados de exemplo

-- Remover o banco de dados existente se ele existir para garantir um ambiente limpo
DROP DATABASE IF EXISTS gestor_marketplace;

-- Criar o banco de dados
CREATE DATABASE gestor_marketplace;
USE gestor_marketplace;

-- Tabela de Usuários (Vendedores)
CREATE TABLE usuario (
    idusuario INT AUTO_INCREMENT PRIMARY KEY,
    cpf BIGINT NOT NULL,
    nome VARCHAR(100) NOT NULL,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    senha INT NOT NULL DEFAULT 0
);

-- Tabela de Produtos (Estoque Marketplace)
CREATE TABLE produto (
    idproduto INT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    tipo VARCHAR(50),
    valor_compra FLOAT NOT NULL,
    valor_venda FLOAT NOT NULL,
    quantidade_estoque INT NOT NULL DEFAULT 0
);

-- Tabela de Compras (Entradas de Estoque)
CREATE TABLE compra (
    idcompra INT AUTO_INCREMENT PRIMARY KEY,
    idproduto INT NOT NULL,
    idusuario INT NOT NULL,
    quantidade INT NOT NULL,
    data_compra TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (idproduto) REFERENCES produto(idproduto),
    FOREIGN KEY (idusuario) REFERENCES usuario(idusuario)
);

-- Tabela de Vendas (Pedidos Marketplace)
CREATE TABLE venda (
    idvenda INT AUTO_INCREMENT PRIMARY KEY,
    idproduto INT NOT NULL,
    idusuario INT NOT NULL,
    quantidade INT NOT NULL,
    data_venda TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (idproduto) REFERENCES produto(idproduto),
    FOREIGN KEY (idusuario) REFERENCES usuario(idusuario)
);

-- Dados de Exemplo: Usuários (Vendedores)
INSERT INTO usuario (idusuario, cpf, nome, usuario, senha) VALUES 
(1, 12345678901, 'João Silva', 'joao.vendedor', 1234),
(2, 98765432109, 'Maria Souza', 'maria.vendas', 4321),
(3, 11122233344, 'Carlos Oliveira', 'carlos.gerente', 5678);

-- Dados de Exemplo: Produtos
INSERT INTO produto (idproduto, nome, tipo, valor_compra, valor_venda, quantidade_estoque) VALUES 
(101, 'Smartphone Galaxy', 'Eletrônicos', 1200.00, 1800.00, 15),
(2022, 'Cadeira Gamer', 'Móveis', 450.00, 890.00, 8),
(303, 'Fone de Ouvido Bluetooth', 'Eletrônicos', 150.00, 250.00, 30),
(4044, 'Teclado Mecânico', 'Eletrônicos', 300.00, 500.00, 12);

-- Dados de Exemplo: Compras (Entradas)
INSERT INTO compra (idproduto, idusuario, quantidade) VALUES 
(101, 1, 10),
(2022, 2, 5),
(303, 1, 20),
(4044, 3, 8);

-- Dados de Exemplo: Vendas (Saídas)
INSERT INTO venda (idproduto, idusuario, quantidade) VALUES 
(101, 2, 2),
(2022, 1, 1),
(303, 3, 5),
(4044, 1, 3);
