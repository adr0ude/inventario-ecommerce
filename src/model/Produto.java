package model;

public class Produto {
	public int id;
    public String nome;
    public double preco;
    public int estoque;
    public int categoriaId;
    public int subcategoriaId;
    public int fornecedorId;
    
    public Produto(int id, String nome, double preco, int estoque,
                  int categoriaId, int subcategoriaId, int fornecedorId){
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.categoriaId = categoriaId;
        this.subcategoriaId = subcategoriaId;
        this.fornecedorId = fornecedorId;
    }
}
