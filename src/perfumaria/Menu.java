package perfumaria;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

import perfumaria.controller.ProdutoController;
import perfumaria.model.Perfume;

public class Menu {

	public static void main(String[] args) {
		
		Scanner leia = new Scanner(System.in);
		int opcao = -1;
		
		ProdutoController perfumes = new ProdutoController();

		int id, tipo;
		String nome, fragrancia;
		double preco;

		perfumes.cadastrar(new Perfume(0, "Bleu de Chanel", 750.00, 1, "Amadeirado Aromático"));
		perfumes.cadastrar(new Perfume(0, "Sauvage Dior", 690.00, 1, "Cítrico Fougère"));
		
		while (true) {
				
			System.out.println(Cores.TEXT_YELLOW_BOLD + Cores.ANSI_BLACK_BACKGROUND
					+ "ººººººººººººººººººººººººººººººººººººººººººººººººººººº");
			System.out.println("                                                     ");
			System.out.println("                  OUD PRIME PERFUMES                 ");
			System.out.println("                                                     ");
			System.out.println("ººººººººººººººººººººººººººººººººººººººººººººººººººººº");
			System.out.println("                                                     ");
			System.out.println("            1 - Listar todos os Produtos             ");
			System.out.println("            2 - Listar Produto pelo ID               ");
			System.out.println("            3 - Cadastrar Produto                    ");
			System.out.println("            4 - Atualizar Produto                    ");
			System.out.println("            5 - Deletar Produto                      ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("ººººººººººººººººººººººººººººººººººººººººººººººººººººº");
			System.out.println("Entre com a opção desejada:                          ");
			System.out.println("                                                     " + Cores.TEXT_RESET);

			try {
				opcao = leia.nextInt();
			} catch (InputMismatchException e) {
				System.out.println("\nDigite um número inteiro válido!");
				leia.nextLine();
				opcao = -1;
			}
            
			if (opcao == 0) {
				System.out.println("\nOud Prime Perfumes - Realçando a sua essência!");
				sobre();
				leia.close();
				System.exit(0);
			}
               
			switch (opcao) {
				case 1:
					System.out.println("\n--- LISTAR TODOS OS PERFUMES ---");
					perfumes.listarTodos(); 
					keyPress();
					break;

				case 2:
					System.out.println("\n--- BUSCAR PERFUME PELO ID ---");
					System.out.print("Digite o ID do perfume: ");
					id = leia.nextInt();
					perfumes.procurarPorId(id);
					keyPress();
					break;

				case 3:
					System.out.println("\n--- CADASTRAR NOVO PERFUME ---");
					System.out.print("Nome do Perfume: ");
					leia.skip("\\R?"); // Limpa o buffer do teclado
					nome = leia.nextLine();
					System.out.print("Preço: R$ ");
					preco = leia.nextDouble();
					System.out.print("Tipo (1-Nacional / 2-Importado): ");
					tipo = leia.nextInt();
					System.out.print("Fragrância (Família Olfativa): ");
					leia.skip("\\R?");
					fragrancia = leia.nextLine();
					
					// Cadastra criando o objeto Perfume com os dados do teclado
					perfumes.cadastrar(new Perfume(0, nome, preco, tipo, fragrancia));
					keyPress();
					break;

				case 4:
					System.out.println("\n--- ATUALIZAR DADOS DO PERFUME ---");
					System.out.print("Digite o ID do perfume que deseja alterar: ");
					id = leia.nextInt();
					
					System.out.print("Novo Nome: ");
					leia.skip("\\R?");
					nome = leia.nextLine();
					System.out.print("Novo Preço: R$ ");
					preco = leia.nextDouble();
					System.out.print("Novo Tipo (1-Nacional / 2-Importado): ");
					tipo = leia.nextInt();
					System.out.print("Nova Fragrância: ");
					leia.skip("\\R?");
					fragrancia = leia.nextLine();
					
					// Cria o objeto atualizado mantendo o ID de busca
					Perfume perfumeAtualizado = new Perfume(id, nome, preco, tipo, fragrancia);
					perfumes.atualizar(perfumeAtualizado);
					keyPress();
					break;

				case 5:
					System.out.println("\n--- DELETAR PERFUME ---");
					System.out.print("Digite o ID do perfume que deseja remover: ");
					id = leia.nextInt();
					perfumes.deletar(id);
					keyPress();
					break;

				default:
					System.out.println("\nOpção Inválida!\n");
					keyPress();
					break;
			}
		}
	}    

	public static void keyPress() {
		try {
			System.out.println("\nPressione Enter para Continuar...");
			System.in.read();
		} catch (IOException e) {
			System.out.println("Você pressionou uma tecla inválida!");
		}
	}

	public static void sobre() {
		System.out.println("ººººººººººººººººººººººººººººººººººººººººººººººººººººº");
		System.out.println("Projeto Desenvolvido por: Jonathan ");
		System.out.println("Jonathan Leao - jonathanl@generation.org");
		System.out.println("://github.com");
		System.out.println("ººººººººººººººººººººººººººººººººººººººººººººººººººººº");
	}
}