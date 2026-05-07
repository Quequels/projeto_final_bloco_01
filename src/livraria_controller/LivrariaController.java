package livraria_controller;


import java.util.ArrayList;
import java.util.List;

import livraria.model.Livro;
import livraria.repository.LivrariaRepository;

public class LivrariaController implements LivrariaRepository {

	private List<Livro> listaLivros = new ArrayList<>();
	private int contador = 0;

	public int gerarId_livro() {
		
		return ++ contador;
	}
	
	@Override
	public void listarTodas() {
		  if (listaLivros.isEmpty()) {
		        System.out.println("Nenhum livro cadastrado.");
		    } else {
		        listaLivros.forEach(Livro::visualizar);
		    }
	}

	@Override
	public void cadastrar(Livro livro) {
		 listaLivros.add(livro);
	        System.out.printf("Livro %s cadastrado com sucesso!%n", livro.getTitulo());
		
	}

	@Override
	public List<Livro> procurarPorAutor(String autor) {
		List<Livro> lista = new ArrayList<>();

	    for (Livro livro : listaLivros) {
	        if (livro.getAutor().toLowerCase().contains(autor.toLowerCase())) {
	            lista.add(livro);
	        }
	    }

	    return lista;
	}

	@Override
	public List<Livro> procurarPorTitulo(String titulo) {

		    List<Livro> lista = new ArrayList<>();

		    for (Livro livro : listaLivros) {
		        if (livro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
		            lista.add(livro);
		        }
		    }

		    return lista;
	}

	@Override
	public List<Livro> procurarPorGenero(String genero) {

		  List<Livro> lista = new ArrayList<>();

		    for (Livro livro : listaLivros) {
		        if (livro.getGenero().toLowerCase().contains(genero.toLowerCase())) {
		            lista.add(livro);
		        }
		    }

		    return lista;
	}

	@Override
	public void atualizar(Livro livro) {
		for (int contador = 0; contador < listaLivros.size(); contador++) {
            if (listaLivros.get(contador).getId_livro() == livro.getId_livro()) {
            	Livro livroExistente = listaLivros.get(contador);

            	livroExistente.setTitulo(livro.getTitulo());
            	livroExistente.setAutor(livro.getAutor());
            	livroExistente.setGenero(livro.getGenero());
            	livroExistente.setAno(livro.getAno());
                return;
            }
        }

        System.out.println("Livro não encontrado.");
		
	}

	@Override
	public void deletar(int id_livro) {
		
		listaLivros.removeIf(l -> l.getId_livro() == id_livro);
		    
		
	}

	

	

}
