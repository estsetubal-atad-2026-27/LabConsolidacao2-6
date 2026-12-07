package pt.estsetubal.atad.consolidacao.objetos;

import java.util.Arrays;

/**
 * ATAD 2026/27 - Laboratorio 7
 *
 * Testes de ordenacao e pesquisa sobre objetos. NAO ALTERAR.
 */
public class MainLivros {

    public static void main(String[] args) {
        Livro[] livros = {
            new Livro("Refactoring", 2018),
            new Livro("Effective Java", 2018),
            new Livro("Clean Code", 2008),
            new Livro("The Pragmatic Programmer", 1999)
        };

        Arrays.sort(livros);
        System.out.println(Arrays.toString(livros));

        System.out.println(Arrays.binarySearch(
            livros, new Livro("Refactoring", 0)));

        Arrays.sort(livros, new PorAno());
        System.out.println(Arrays.toString(livros));
    }
}
