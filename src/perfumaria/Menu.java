package perfumaria;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {

	public static void main(String[] args) {
		
		Scanner leia = new Scanner(System.in);
		int opcao = -1; // Começamos com -1 para ele não sair sozinho no início
		
		while (true) {
				
			System.out.println("ººººººººººººººººººººººººººººººººººººººººººººººººººººº");
			System.out.println("                                                     ");
			System.out.println("                  OUD PRIME PERFUMES                 ");
			System.out.println("                                                     ");
			System.out.println("ººººººººººººººººººººººººººººººººººººººººººººººººººººº");
			System.out.println("            1 - Listar todos os Produtos             ");
			System.out.println("            2 - Listar Produto pelo ID               ");
			System.out.println("            3 - Cadastrar Produto                    ");
			System.out.println("            4 - Atualizar Produto                    ");
			System.out.println("            5 - Deletar Produto                      ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("ººººººººººººººººººººººººººººººººººººººººººººººººººººº");
			System.out.print("Entre com a opção desejada: ");

			// 1º: Pegamos o número digitado
			try {
				opcao = leia.nextInt();
			} catch (InputMismatchException e) {
				System.out.println("\nDigite um número inteiro válido!");
				leia.nextLine();
				opcao = -1; // Mantém no laço caso digitem letras
			}
            
			// 2º: Se for 0, encerra o programa
			if (opcao == 0) {
				System.out.println("\nOud Prime Perfumes - Realçando a sua essência!");
				sobre();
				leia.close();
				System.exit(0);
			}
               
			// 3º: Direciona conforme o número escolhido
			switch (opcao) {
				case 1:
					System.out.println("\n Listar todos os Perfumes\n");
					keyPress();
					break;
				case 2:
					System.out.println("\n Buscar Perfume pelo ID\n");
					keyPress();
					break;
				case 3:
					System.out.println("\n Cadastrar Produto\n");
					keyPress();
					break;
				case 4:
					System.out.println("\n Atualizar Produto\n");
					keyPress();
					break;
				case 5:
					System.out.println("\n Deletar Produto\n");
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
		System.out.println("*****************************************************");
		System.out.println("Projeto Desenvolvido por: ");
		System.out.println("Seu Nome Completo - seu.email@generation.org");
		System.out.println("://github.com");
		System.out.println("*****************************************************");
	}
}