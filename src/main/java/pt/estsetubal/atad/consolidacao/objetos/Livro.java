package pt.estsetubal.atad.consolidacao.objetos;

/**
 * ATAD 2026/27 - Laboratorio 7
 *
 * Livro imutavel: titulo e ano sao final; nao ha setters.
 *
 * O contrato de igualdade e o hashCode ja estao implementados (por titulo+ano).
 * A implementar: compareTo (ordem natural por titulo).
 */
public class Livro implements Comparable<Livro> {

    private final String titulo;
    private final int ano;

    public Livro(String titulo, int ano) {
        this.titulo = titulo;
        this.ano = ano;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAno() {
        return ano;
    }

    @Override
    public int compareTo(Livro outro) {
        // TODO: ordem natural por titulo.
        return 0;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Livro)) {
            return false;
        }
        Livro l = (Livro) other;
        return titulo.equals(l.titulo) && ano == l.ano;
    }

    @Override
    public int hashCode() {
        return 31 * titulo.hashCode() + ano;
    }

    @Override
    public String toString() {
        return titulo + " (" + ano + ")";
    }
}
