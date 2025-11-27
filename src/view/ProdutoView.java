package view;

import model.*;
import java.util.List;

public class ProdutoView {
    public void exibirVitrine(List<Produto> produtos, String moeda, DadosJson dadosAux) {
        System.out.println("\n============= 🛒 VITRINE DE PRODUTOS =============");
        for (Produto p : produtos) {
        	Categoria c = dadosAux.getCategoriaById(p.categoriaId);
            Fornecedor f = dadosAux.getFornecedorById(p.fornecedorId);
            
            System.out.println("ID: " + p.id);
            System.out.println("Produto: " + p.nome);
            System.out.println("Preço: " + p.preco);
            System.out.println("Estoque: " + p.estoque);
            System.out.println("Categoria: " + (c != null ? c.nome : "N/A"));
            System.out.println("Fornecedor: " + (f != null ? f.nome : "N/A"));
            System.out.println("----------------------------------------------------");
        }
    }
    
    public void listarProdutos(List<Produto> produtos) {
        System.out.println("\n============= 🛒 LISTA DE PRODUTOS =============");
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto encontrado.");
            return;
        }
        for (Produto p : produtos) {
            System.out.println("ID: " + p.id + " | Nome: " + p.nome);
        }
        
    }
    
    public void listarCategorias(List<Categoria> categorias) {
        System.out.println("\n============= 🏷️ LISTA DE CATEGORIAS =============");
        if (categorias.isEmpty()) {
            System.out.println("Nenhuma categoria encontrada.");
            return;
        }
        for (Categoria c : categorias) {
            System.out.println("ID: " + c.id + " | Nome: " + c.nome);
        }
        System.out.println("----------------------------------------------------");
    }
    
    public void listarSubcategorias(List<Subcategoria> subcategorias) {
        System.out.println("\n============= 🏷️ LISTA DE SUBCATEGORIAS =============");
        if (subcategorias.isEmpty()) {
            System.out.println("Nenhuma subcategoria encontrada.");
            return;
        }
        for (Subcategoria c : subcategorias) {
            System.out.println("ID: " + c.id + " | Nome: " + c.nome);
        }
        System.out.println("----------------------------------------------------");
    }
    
    public void listarFornecedores(List<Fornecedor> fornecedores) {
        System.out.println("\n============= 🚚 LISTA DE FORNECEDORES =============");
        if (fornecedores.isEmpty()) {
            System.out.println("Nenhum fornecedor encontrado.");
            return;
        }
        for (Fornecedor f : fornecedores) {
            System.out.println("ID: " + f.id + " | Nome: " + f.nome + " | Contato: " + f.contato);
        }
        System.out.println("----------------------------------------------------");
    }
    
    public void exibirResultadosBusca(List<Produto> resultados, String termo, DadosJson dados) {
        System.out.println("\n=== 🔎 RESULTADOS DA BUSCA por: " + termo + " ===");
        if (resultados.isEmpty()) {
            System.out.println("Nenhum produto encontrado com o termo '" + termo + "'.");
            return;
        }
        
        System.out.println("Total de resultados: " + resultados.size());
        exibirVitrine(resultados, "BRL", dados);
    }
}