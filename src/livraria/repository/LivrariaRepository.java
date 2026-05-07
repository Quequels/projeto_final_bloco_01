package livraria.repository;

import java.util.List;

import livraria.model.Livro;

public interface LivrariaRepository {
	 public void listarTodas();
	    public void cadastrar(Livro livro);
	    public List<Livro> procurarPorAutor(String autor);
	    public List<Livro> procurarPorTitulo(String titulo);
	    public List<Livro> procurarPorGenero(String genero);
	    public void atualizar(Livro livro);
	    public void deletar(int numero);
		
}
