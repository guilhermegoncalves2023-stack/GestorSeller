-- Script de Criação do Banco de Dados para o Sistema Gestor Marketplace
-- Autores: João Paulo Gonçalves Barros e Guilherme Baldo Gonçalves

CREATE DATABASE IF NOT EXISTS gestor_marketplace;
USE gestor_marketplace;

-- Tabela de Usuários (Vendedores)
CREATE TABLE IF NOT EXISTS usuario (
    idusuario INT AUTO_INCREMENT PRIMARY KEY,
    cpf BIGINT NOT NULL, -- Removida restrição de CPF único conforme solicitado
    nome VARCHAR(100) NOT NULL,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    senha INT DEFAULT 0
);

-- Tabela de Produtos (Estoque Marketplace)
CREATE TABLE IF NOT EXISTS produto (
    idproduto INT PRIMARY KEY, -- O ID do produto pode ter qualquer número de dígitos
    nome VARCHAR(100) NOT NULL,
    tipo VARCHAR(50),
    valor_compra FLOAT NOT NULL,
    valor_venda FLOAT NOT NULL,
    quantidade_estoque INT NOT NULL DEFAULT 0
);

-- Tabela de Compras (Entradas de Estoque)
CREATE TABLE IF NOT EXISTS compra (
    idcompra INT AUTO_INCREMENT PRIMARY KEY,
    idproduto INT NOT NULL,
    idusuario INT NOT NULL,
    quantidade INT NOT NULL,
    data_compra TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (idproduto) REFERENCES produto(idproduto),
    FOREIGN KEY (idusuario) REFERENCES usuario(idusuario)
);

-- Tabela de Vendas (Pedidos Marketplace)
CREATE TABLE IF NOT EXISTS venda (
    idvenda INT AUTO_INCREMENT PRIMARY KEY,
    idproduto INT NOT NULL,
    idusuario INT NOT NULL,
    quantidade INT NOT NULL,
    data_venda TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (idproduto) REFERENCES produto(idproduto),
    FOREIGN KEY (idusuario) REFERENCES usuario(idusuario)
);

-- Dados de Exemplo: 2 Usuários (Vendedores)
-- Qualquer CPF de 11 dígitos e senha de 4 dígitos é aceito
INSERT INTO usuario (idusuario, cpf, nome, usuario, senha) VALUES 
(1, 12345678901, 'João Silva', 'joao.vendedor', 1234),
(2, 98765432109, 'Maria Souza', 'maria.vendas', 4321)
ON DUPLICATE KEY UPDATE nome=VALUES(nome);

-- Dados de Exemplo: 2 Produtos
-- IDs de produtos com diferentes números de dígitos como exemplo
INSERT INTO produto (idproduto, nome, tipo, valor_compra, valor_venda, quantidade_estoque) VALUES 
(101, 'Smartphone Galaxy', 'Eletrônicos', 1200.00, 1800.00, 15),
(2022, 'Cadeira Gamer', 'Móveis', 450.00, 890.00, 8)
ON DUPLICATE KEY UPDATE nome=VALUES(nome);

-- Dados de Exemplo: 2 Compras (Entradas)
INSERT INTO compra (idproduto, idusuario, quantidade) VALUES 
(101, 1, 10),
(2022, 2, 5)
ON DUPLICATE KEY UPDATE idproduto=VALUES(idproduto);

-- Dados de Exemplo: 2 Vendas (Saídas)
INSERT INTO venda (idproduto, idusuario, quantidade) VALUES 
(101, 2, 2),
(2022, 1, 1)
ON DUPLICATE KEY UPDATE idproduto=VALUES(idproduto);
