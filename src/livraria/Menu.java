package livraria;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import livraria.model.*;
import livraria_controller.LivrariaController;
import livraria.util.Cores;


 public class Menu {
	private static final Scanner leia = new Scanner(System.in);
	private static LivrariaController controller = new LivrariaController();
	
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
		System.out.println("                                                       "+ Cores.TEXT_RESET);

		try {
			opcao = leia.nextInt();
			leia.nextLine();
		} catch (InputMismatchException e) {
			opcao = -1;
			System.out.println("\nDigite um número inteiro!");
			leia.nextLine();
		}
		
		if (opcao == 0) {
			System.out.println( "            A livraria agradece a visita!           ");
			System.out.println( "      ⊹₊˚‧︵‿₊୨ᰔ୧₊‿︵‧˚₊⊹ Volte Sempre ⊹₊˚‧︵‿₊୨ᰔ୧₊‿︵‧˚₊⊹      ");
			sobre();
			leia.close();
			System.exit(0);
		}

		switch (opcao) {
		case 1:
			System.out.println(Cores.TEXT_WHITE + "Adicionar livro\n\n");
			
			cadastrarLivros();
			
			keyPress();
			break;
			
		case 2:
			System.out.println(Cores.TEXT_WHITE + "Listar todos os livros\n\n");
			
			listar();
			
			keyPress();
			break;
			
		case 3: 
			System.out.println(Cores.TEXT_PINK + Cores.ANSI_BLACK_BACKGROUND + "    ⊹₊˚‧︵‿₊୨ᰔ୧₊‿︵‧˚₊⊹ Buscar por Titulo ⊹₊˚‧︵‿₊୨ᰔ୧₊‿︵‧˚₊⊹     ");
			System.out.println("******************************************************");
			int submenu;
			
			System.out.println(Cores.TEXT_PINK + Cores.ANSI_BLACK_BACKGROUND +"            1 - Buscar por Autor                      ");
			System.out.println("            2 - Buscar por Titulo                     ");
			System.out.println("            3 - Buscar por Genero                     ");
			System.out.println("******************************************************");
			System.out.println("Entre com a opção desejada:                           ");
			System.out.println("                                                      "+ Cores.TEXT_RESET);
			submenu = leia.nextInt();
			leia.nextLine();
			
			switch (submenu) {
				case 1: 
					procurarPorAutor();
					keyPress();
					
					break;
					
				case 2:
					procurarPorTitulo();
					keyPress();
					break;
					
				case 3: 
					procurarPorGenero();
			}
			
			keyPress();
			break;
			
		case 4:
			System.out.println(Cores.TEXT_WHITE + "Atualizar livros\n\n");
			atualizar();
			keyPress();
			break;
			
		case 5:
			System.out.println(Cores.TEXT_WHITE + "Apagar livros\n\n");
			deletar();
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
		System.out.println("***********************************************************");
		System.out.println("Projeto Desenvolvido por:Queren Gomes⊹₊˚‧︵‿₊୨ᰔ୧₊‿︵‧˚₊⊹         ");
		System.out.println("Generation Brasil - generation@generation.org              ");
		System.out.println("https://github.com/Quequels/projeto_final_bloco_01         ");
		System.out.println("***********************************************************");
	}
	
	public static void listar() {
	    controller.listarTodas();
	}
	
	public static void cadastrarLivros() {
		 System.out.print("Digite o título do livro: ");
		    String titulo = leia.nextLine();

		    System.out.print("Digite o nome do autor: ");
		    String autor = leia.nextLine();

		    System.out.print("Digite o gênero: ");
		    String genero = leia.nextLine();

		    System.out.print("Digite o ano do livro: ");
		    int ano = Integer.parseInt(leia.nextLine());

		    System.out.print("Quantidade de páginas: ");
		    int paginas = Integer.parseInt(leia.nextLine());
		    
		    
		    System.out.print("É colorido? (S/N): ");
		    String resp = leia.nextLine();
		    boolean colorido = resp.equalsIgnoreCase("S");

		
		    leia.nextLine();

		    Manga manga = new Manga(
		        titulo,
		        autor,
		        genero,
		        ano,
		        colorido,
		        paginas
		    );

		    manga.setId_livro(controller.gerarId_livro());

		    controller.cadastrar(manga);
		
	}
	
	public static void procurarPorAutor() {
		System.out.print("Digite o nome do autor: ");
	    String autor = leia.nextLine();

	    List<Livro> livros = controller.procurarPorAutor(autor);

	    if (livros.isEmpty()) {
	        System.out.println("Nenhum livro encontrado.");
	    } else {
	        livros.forEach(Livro::visualizar);
	    }
	}
	
	public static void procurarPorTitulo() {
		  System.out.print("Digite o título do livro: ");
		  String titulo = leia.nextLine();

		  List<Livro> livros = controller.procurarPorTitulo(titulo);

		  if (livros.isEmpty()) {
			    System.out.println("Nenhum livro encontrado.");
			} else {
			    livros.forEach(Livro::visualizar);
			}
	}

	public static void procurarPorGenero() {
		System.out.print("Digite o gênero: ");
		String genero = leia.nextLine();

	    List<Livro> livros = controller.procurarPorGenero(genero);

	    if (livros.isEmpty()) {
	        System.out.println("Nenhum livro encontrado.");
	    } else {
	        livros.forEach(Livro::visualizar);
	    }
	}
	public static void atualizar() {
		 System.out.print("Digite o ID do livro: ");
		    int id = leia.nextInt();
		    leia.nextLine();

		    System.out.print("Novo título: ");
		    String titulo = leia.nextLine();

		    System.out.print("Novo autor: ");
		    String autor = leia.nextLine();

		    System.out.print("Novo gênero: ");
		    String genero = leia.nextLine();

		    System.out.print("Novo ano: ");
		    int ano = leia.nextInt();
		    leia.nextLine();

		    System.out.print("É colorido? (S/N): ");
		    String resp = leia.nextLine();
		    boolean colorido = resp.equalsIgnoreCase("S");

		    System.out.print("Quantidade de páginas: ");
		    int paginas = leia.nextInt();
		    leia.nextLine();

		    Manga mangaAtualizado = new Manga(
		        titulo,
		        autor,
		        genero,
		        ano,
		        colorido,
		        paginas
		    );

		    mangaAtualizado.setId_livro(id);

		    controller.atualizar(mangaAtualizado);
	}
	
	public static void deletar() {
		System.out.printf("Digite id do livro ");
		int id_livro = leia.nextInt();
		leia.nextLine();
		
		System.out.print("\nTem certeza que deseja excluir? (S/N): ");
		String confirmacao = leia.nextLine();
		
		if(confirmacao.equalsIgnoreCase("S")) {
			controller.deletar(id_livro);
		} else {
			System.out.println("\nOperação cancelada.");
		}
	}
	
	public static void keyPress() {
		System.out.println(Cores.TEXT_RESET + "\n\nPressione Enter para Continuar...");
		leia.nextLine();
	}
}
 
 


