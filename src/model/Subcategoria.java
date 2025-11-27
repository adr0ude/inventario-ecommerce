package model;

public class Subcategoria {
	public int id;
    public int categoriaId;
    public String nome;
    
    public Subcategoria(int id, int categoriaId, String nome){
        this.id = id;
        this.categoriaId = categoriaId;
        this.nome = nome;
    }
}
