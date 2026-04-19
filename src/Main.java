/*
1. Modelagem de Biblioteca: Crie as classes Livro, Autor e Biblioteca. A classe
Biblioteca deve ser capaz de adicionar novos livros e buscar livros por título ou
por autor.
*/

public class Main {
    public static void main(String[] args) {
        Autor a1 = new Autor("Guilherme");
        Autor a2 = new Autor("Joao");
        //Autor a3 = new Autor("Pedro");

        Livro l1 = new Livro("O Perdão", a1);
        Livro l2 = new Livro("O Lamento", a1);
        Livro l3 = new Livro("A discordia", a2);

        Biblioteca b = new Biblioteca();

        b.adicionar_livro(l1);
        b.adicionar_livro(l2);
        b.adicionar_livro(l3);

        b.buscar_livro_titulo("A discordia");
        b.buscar_livro_autor("Guilherme");
    }
}