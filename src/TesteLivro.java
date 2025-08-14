import java.util.Scanner;

public class TesteLivro
{
    public static void main(String[] args)
    {
        Scanner leitor = new Scanner(System.in);
        Livro meuLivro = new Livro();
        meuLivro.titulo = "Harry Potter";
        meuLivro.editora = "Rocco";
        meuLivro.valor = 35.99;
        meuLivro.paginas = 298;
        meuLivro.resumo = "Harry Potter e um garoto";
        meuLivro.autor = "J.k. Rowling";
        meuLivro.tipoCapa = "Capa Dura";
        System.out.println(meuLivro.titulo + " foi escrito por " + meuLivro.autor + " e tem " + meuLivro.paginas + " paginas ");
        Livro livroDaFatima = new Livro();
        livroDaFatima.titulo = "Java";
        Livro favorito = new Livro();
    }
}
