package pt.estsetubal.atad.consolidacao.pesquisa;

/**
 * ATAD 2026/27 - Laboratorio 7
 *
 * Pesquisa binaria recursiva.
 *
 * A implementar: pesquisaBinaria.
 *
 * O contador `chamadas` ja esta a ser incrementado no inicio do metodo.
 * Nao alteres o `main`.
 */
public class PesquisaBinaria {

    static int chamadas = 0;

    /**
     * Procura {@code chave} no subarray ordenado {@code a[esq..dir]}.
     * Pre-condicao: {@code a[esq..dir]} esta ordenado por ordem crescente.
     *
     * @return o indice da chave, ou -1 se nao existir
     */
    static int pesquisaBinaria(int[] a, int chave, int esq, int dir) {
        chamadas++;
        // TODO: caso base esq > dir -> -1; meio seguro; comparar;
        //       reduzir para a metade esquerda ou direita.
        return -1;
    }

    public static void main(String[] args) {
        int[] a = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        int[] chaves = {2, 23, 50, 91};

        for (int chave : chaves) {
            chamadas = 0;
            int indice = pesquisaBinaria(a, chave, 0, a.length - 1);
            System.out.println(chave + " -> " + indice
                + " (" + chamadas + " chamadas)");
        }
    }
}
