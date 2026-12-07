package pt.estsetubal.atad.consolidacao.mutabilidade;

/**
 * ATAD 2026/27 - Laboratorio 7
 *
 * Livro mutavel: o titulo e final, mas o ano pode mudar com setAno.
 *
 * A implementar: equals e hashCode (por titulo+ano).
 * O toString e os getters estao implementados.
 *
 * CUIDADO: o hashCode depende do ano, que e mutavel.
 */
public class LivroMutavel {

    private final String titulo;
    private int ano;

    public LivroMutavel(String titulo, int ano) {
        this.titulo = titulo;
        this.ano = ano;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    @Override
    public boolean equals(Object other) {
        // TODO: igualdade por titulo+ano.
        return false;
    }

    @Override
    public int hashCode() {
        // TODO: coerente com equals.
        return 0;
    }

    @Override
    public String toString() {
        return titulo + " (" + ano + ")";
    }
}
