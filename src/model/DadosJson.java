package model;

import java.util.ArrayList;
import java.util.List;

public class DadosJson {
    public List<Categoria> categorias = new ArrayList<>();
    public List<Subcategoria> subcategorias = new ArrayList<>();
    public List<Fornecedor> fornecedores = new ArrayList<>();
    public List<Produto> produtos = new ArrayList<>();

    public Categoria getCategoriaById(int categoriaId) {
        for (Categoria c : categorias) {
            if (c.id == categoriaId) {
                return c;
            }
        }
        return null;
    }

    public Subcategoria getSubCategoriaById(int subcategoriaId) {
        for (Subcategoria sc : subcategorias) {
            if (sc.id == subcategoriaId) {
                return sc;
            }
        }
        return null;
    }

    public Fornecedor getFornecedorById(int fornecedorId) {
        for (Fornecedor f : fornecedores) {
            if (f.id == fornecedorId) {
                return f;
            }
        }
        return null;
    }

    public List<Produto> buscarProdutosPorNome(String termo) {
        List<Produto> resultados = new ArrayList<>();
        String termoLower = termo.toLowerCase();
        for (Produto p : produtos) {
            if (p.nome.toLowerCase().contains(termoLower)) {
                resultados.add(p);
            }
        }
        return resultados;
    }
}