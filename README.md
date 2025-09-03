# 🛒 Sistema de Gestão de Vendas

Sistema backend simples para gerenciar clientes, produtos e vendas.

## Endpoints
- `GET /produtos` → lista produtos
- `GET /clientes` → lista clientes
- `POST /vendas?cliente=nome&produto=produto` → registra venda

## Tecnologias
- Java
- Spark Java
- Collections simples

## Como rodar
```bash
javac -cp spark-core-2.9.3.jar src/api/Main.java
java -cp .:spark-core-2.9.3.jar src.api.Main
```