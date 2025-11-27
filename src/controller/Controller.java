package controller;

import model.DadosJson;
import service.ProdutoService;
import view.ProdutoView;

import java.util.Scanner;

public class Controller {

	public static void main(String args[]) {
        ProdutoService service = new ProdutoService();
        ProdutoView view = new ProdutoView();
        DadosJson dadosCompletos = null;
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Inicializando Aplicação E-commerce...");

        try {
            dadosCompletos = service.buscarTodosOsDadosCompletos();
            System.out.println("✅ Dados do inventário carregados com sucesso!");

        } catch (Exception e) {
            System.err.println("❌ Erro ao conectar ou processar dados da API mock: " + e.getMessage());
            System.err.println("Encerrando aplicação.");
            return;
        }

        while (true) {
            exibirMenu();
            if (scanner.hasNextLine()) {
                String escolha = scanner.nextLine().trim();

                try {
                    switch (escolha) {
                        case "1":
                            view.exibirVitrine(dadosCompletos.produtos, "BRL", dadosCompletos);
                            break;
                        case "2":
                            view.listarProdutos(dadosCompletos.produtos);
                            break;
                        case "3":
                            view.listarCategorias(dadosCompletos.categorias);
                            break;
                        case "4":
                            view.listarSubcategorias(dadosCompletos.subcategorias);
                            break;
                        case "5":
                            view.listarFornecedores(dadosCompletos.fornecedores);
                            break;
                        case "6":
                            realizarBusca(scanner, view, dadosCompletos);
                            break;
                        case "0":
                            System.out.println("Encerrando o sistema de inventário. Até mais!");
                            scanner.close();
                            return;
                        default:
                            System.out.println("Opção inválida. Digite um número de 0 a 6.");
                    }
                } catch (Exception e) {
                    System.err.println("Ocorreu um erro durante a execução da opção: " + e.getMessage());
                }
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n================== MENU PRINCIPAL ==================");
        System.out.println("1. Exibir Vitrine de Produtos");
        System.out.println("2. Listar Produtos");
        System.out.println("3. Listar Categorias");
        System.out.println("4. Listar Subcategorias");
        System.out.println("5. Listar Fornecedores");
        System.out.println("6. Pesquisar Produto");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }
    
    private static void realizarBusca(Scanner scanner, ProdutoView view, DadosJson dados) {
        System.out.print("Digite o nome do produto: ");
        if (scanner.hasNextLine()) {
            String termo = scanner.nextLine().trim();
            
            var resultados = dados.buscarProdutosPorNome(termo); 
            view.exibirResultadosBusca(resultados, termo, dados);
        }
    }
}