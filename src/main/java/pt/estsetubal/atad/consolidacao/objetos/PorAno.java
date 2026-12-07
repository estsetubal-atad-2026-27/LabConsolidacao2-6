package pt.estsetubal.atad.consolidacao.objetos;

import java.util.Comparator;

/**
 * ATAD 2026/27 - Laboratorio 7
 *
 * Ordem externa de Livro: por ano crescente; em caso de empate, por titulo.
 *
 * A implementar: compare.
 */
public class PorAno implements Comparator<Livro> {

    @Override
    public int compare(Livro a, Livro b) {
        // TODO: ano crescente; se os anos forem iguais, desempatar por titulo.
        return 0;
    }
}
