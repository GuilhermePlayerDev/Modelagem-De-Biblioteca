import java.util.ArrayList;

public class Biblioteca {
    ArrayList<Livro> colecao = new ArrayList<>();

    public Biblioteca()
    {

    }

    public void adicionar_livro(Livro l)
    {
        this.colecao.add(l);
    }
    public void buscar_livro_titulo(String t)
    {
        for (int i =0; i<colecao.size();i++)
        {
            if(colecao.get(i).titulo==t)
            {
                System.out.println("Livro: " +colecao.get(i).titulo + " " + "Autor: " + colecao.get(i).autor.nome);
            }
        }
    }
    public void buscar_livro_autor(String a)
    {
        for (int i =0; i<colecao.size();i++)
        {
            if(colecao.get(i).autor.nome==a)
            {
                System.out.println("Livro: " +colecao.get(i).titulo + " " + "Autor: " + colecao.get(i).autor.nome);
            }
        }
    }
}
