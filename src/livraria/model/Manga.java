package livraria.model;

public class Manga extends Livro {
	
	private int qntd_paginas;
	private boolean colorido;
	
	public Manga(String titulo, String autor, String genero, int ano, boolean colorido, int qntd_paginas) {
		super(titulo, autor, genero, ano, 0);
		
		this.colorido = colorido;
		this.qntd_paginas = qntd_paginas;
	}

	public int getQntd_paginas() {
		return qntd_paginas;
	}

	public void setQntd_paginas(int qntd_paginas) {
		this.qntd_paginas = qntd_paginas;
	}

	public boolean isColorido() {
		return colorido;
	}

	public void setColorido(boolean colorido) {
		this.colorido = colorido;
	}
	
	@Override
	public void visualizar() {
		System.out.println("\nDados do Mangá:");
		System.out.println("ID: " + this.id_livro);
        System.out.println("Título: " + this.titulo);
        System.out.println("Autor: " + this.autor);
        System.out.println("Gênero: " + this.genero);
        System.out.println("Ano: " + this.ano);
		System.out.println("Quantidade de páginas " + this.qntd_paginas);
		System.out.println("Colorido: " + (this.colorido ? "Sim" : "Não"));
	}
	
	}


