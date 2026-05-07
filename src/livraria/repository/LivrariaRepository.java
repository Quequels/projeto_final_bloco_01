package livraria.repository;

import livraria.model.Livro;

public interface LivrariaRepository {
    public void listarTodas();
    public void cadastrar(Livro livro);
    public void procurarPorAutor(String autor);
    public void procurarPorTitulo(String titulo);
    public void procurarPorGenero(String genero);
    public void atualizar(Livro livro);
    public void deletar(int numero);
}
