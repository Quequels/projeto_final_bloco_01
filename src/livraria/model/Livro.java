package livraria.model;

public abstract class Livro {

		
	protected String titulo;
	protected String autor;
	protected String genero;
	protected int ano;
	protected int id_livro;
		
	
		public Livro (String titulo, String autor, String genero, int ano, int id_livro) {
			this.titulo = titulo;
			this.autor = autor;
			this.genero = genero;
			this.id_livro= id_livro;
			this.ano = ano;

		}



		public String getTitulo() {
			return titulo;
		}

		public void setTitulo(String titulo) {
			this.titulo = titulo;
		}

		public String getAutor() {
			return autor;
		}

		public void setAutor(String autor) {
			this.autor = autor;
		}

		public String getGenero() {
			return genero;
		}

		public void setGenero(String genero) {
			this.genero = genero;
		}

		public int getAno() {
			return ano;
		}

		public void setAno(int ano) {
			this.ano = ano;
		}
		
		public int getId_livro() {
			return id_livro;
			}
		
		public void setId_livro(int id_livro) {
		    this.id_livro = id_livro;
		}
		
		public abstract void visualizar();

		
}
