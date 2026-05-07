package livraria;

import java.util.InputMismatchException;
import java.util.Scanner;

import livraria.util.Cores;


 public class Menu {
	private static final Scanner leia = new Scanner(System.in);
	
	public static void main(String[] args) {

		while (true) {	
		int opcao;
	
		
		System.out.println(Cores.TEXT_PINK + Cores.ANSI_BLACK_BACKGROUND + "*******************************************************");
		System.out.println("                                                       ");
		System.out.println("        ⊹₊˚‧︵‿₊୨ᰔ୧₊‿︵‧˚₊⊹LIVRARIA LEVI⊹₊˚‧︵‿₊୨ᰔ୧₊‿︵‧˚₊⊹        ");
		System.out.println("                                                       ");
		System.out.println("*******************************************************");
		System.out.println("                                                       ");
		System.out.println("            1 - Adicionar livro                        ");
		System.out.println("            2 - Listar todos os livros                 ");
		System.out.println("            3 - Buscar livro                           ");
		System.out.println("            4 - Atualizar livros                       ");
		System.out.println("            5 - Apagar livro                           ");
		System.out.println("            0 - Sair                                   ");
		System.out.println("                                                       ");
		System.out.println("*******************************************************");
		System.out.println("Entre com a opção desejada:                            ");
		System.out.println("                                                       ");

		try {
			opcao = leia.nextInt();
			leia.nextLine();
		} catch (InputMismatchException e) {
			opcao = -1;
			System.out.println("\nDigite um número inteiro!");
			leia.nextLine();
		}
		
		if (opcao == 0) {
			System.out.println( "\nA livraria agradece a visita!");
			System.out.println( "\n⊹₊˚‧︵‿₊୨ᰔ୧₊‿︵‧˚₊⊹ Volte Sempre ⊹₊˚‧︵‿₊୨ᰔ୧₊‿︵‧˚₊⊹  ");
			
			leia.close();
			System.exit(0);
		}

		switch (opcao) {
		case 1:
			System.out.println(Cores.TEXT_WHITE + "Adicionar livro\n\n");

			keyPress();
			break;
			
		case 2:
			System.out.println(Cores.TEXT_WHITE + "Listar todos os livros\n\n");
			
			keyPress();
			break;
			
		case 3:
			System.out.println(Cores.TEXT_WHITE + "Buscar livros\n\n");
			
			keyPress();
			break;
			
		case 4:
			System.out.println(Cores.TEXT_WHITE + "Atualizar livros\n\n");

			keyPress();
			break;
			
		case 5:
			System.out.println(Cores.TEXT_WHITE + "Apagar livros\n\n");
			
			keyPress();
			break;
		
		default:
			System.out.println(Cores.TEXT_PURPLE_BOLD + "\nOpção Inválida!\n" + Cores.TEXT_RESET);
			
			keyPress();
			break;
		}
	}
						
}
	
	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: Queren Gomes");
		System.out.println("Generation Brasil - generation@generation.org");
		System.out.println("https://github.com/Quequels/projeto_final_bloco_01");
		System.out.println("*********************************************************");
	}
	
	public static void listar() {
		
	}
	public static void cadastrarLivros() {
		
	}
	
	public static void procurarPorAutor() {
		
	}
	
	public static void procurarPorTitulo() {
		
	}

	public static void procurarPorGenero() {
		
	}
	public static void atualizar() {
		
	}
	
	public static void deletar() {
		
	}
	
	public static void adicionarLivrosTeste() {
		
	}
	public static void keyPress() {
		System.out.println(Cores.TEXT_RESET + "\n\nPressione Enter para Continuar...");
		leia.nextLine();
	}
}
 
 


