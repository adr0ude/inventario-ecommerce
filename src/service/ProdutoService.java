package service;

import model.*;
import java.io.*;
import java.net.*;
import javax.json.*; 

public class ProdutoService {
    
    private static final String API_BASE_URL = "http://localhost:3000";
    public DadosJson buscarTodosOsDadosCompletos() throws Exception {
        
        DadosJson dadosCompletos = new DadosJson();
        
        JsonArray arrCat  = getJsonArrayFromApi(API_BASE_URL + "/categorias");
        JsonArray arrSub  = getJsonArrayFromApi(API_BASE_URL + "/subcategorias");
        JsonArray arrForn = getJsonArrayFromApi(API_BASE_URL + "/fornecedores");
        JsonArray arrProd = getJsonArrayFromApi(API_BASE_URL + "/produtos");
        
        for (JsonValue v : arrCat) {
            JsonObject o = v.asJsonObject();
            dadosCompletos.categorias.add(new Categoria(
                readInt(o, "id"), 
                o.getString("nome")
            ));
        }

        for (JsonValue v : arrSub) {
            JsonObject o = v.asJsonObject();
            dadosCompletos.subcategorias.add(new Subcategoria(
                readInt(o, "id"), 
                readInt(o, "categoriaId"), 
                o.getString("nome")
            ));
        }

        for (JsonValue v : arrForn) {
            JsonObject o = v.asJsonObject();
            dadosCompletos.fornecedores.add(new Fornecedor(
                readInt(o, "id"), 
                o.getString("nome"), 
                o.getString("contato")
            ));
        }

        for (JsonValue v : arrProd) {
            JsonObject o = v.asJsonObject();
            dadosCompletos.produtos.add(new Produto(
                readInt(o, "id"), 
                o.getString("nome"), 
                readDouble(o, "preco"), 
                readInt(o, "estoque"), 
                readInt(o, "categoriaId"), 
                readInt(o, "subcategoriaId"), 
                readInt(o, "fornecedorId")
            ));
        }
        
        return dadosCompletos;
    }

    private JsonArray getJsonArrayFromApi(String link) throws Exception {
        URL url = new URI(link).toURL();
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.connect();

        try (InputStream is = con.getInputStream();
             JsonReader reader = Json.createReader(is)) {

            return reader.readArray();
        }
    }

    private int readInt(JsonObject obj, String campo) {
        JsonValue v = obj.get(campo);
        if (v == null) {
            return 0;
        }
        switch (v.getValueType()) {
            case NUMBER:
                return obj.getInt(campo);
            case STRING:
                return Integer.parseInt(obj.getString(campo));
            default:
                throw new RuntimeException("Campo '" + campo + "' não é inteiro.");
        }
    }

    private double readDouble(JsonObject obj, String campo) {
        JsonValue v = obj.get(campo);
        if (v == null) {
            return 0.0;
        }
        switch (v.getValueType()) {
            case NUMBER:
                return obj.getJsonNumber(campo).doubleValue();
            case STRING:
                return Double.parseDouble(obj.getString(campo));
            default:
                throw new RuntimeException("Campo '" + campo + "' não é número.");
        }
    }
}