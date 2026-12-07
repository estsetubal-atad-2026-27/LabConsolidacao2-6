package pt.estsetubal.atad.consolidacao.mutabilidade;

import java.util.HashSet;
import java.util.Set;

/**
 * ATAD 2026/27 - Laboratorio 7
 *
 * Mutabilidade e HashSet. NAO ALTERAR.
 *
 * O objeto e inserido no set com um hashCode; se o estado mudar depois,
 * o hashCode muda e o objeto pode ficar "perdido" no balde antigo.
 */
public class MainHashSet {

    public static void main(String[] args) {
        Set<LivroMutavel> set = new HashSet<>();

        LivroMutavel a = new LivroMutavel("Effective Java", 2018);
        LivroMutavel b = new LivroMutavel("Effective Java", 2020);

        set.add(a);
        set.add(b);

        System.out.println(set.size());                    // 2
        System.out.println(a.equals(b));                   // false
        System.out.println(a.hashCode() == b.hashCode());  // false

        b.setAno(2018);                                    // torna-os iguais

        System.out.println(a.equals(b));                   // true
        System.out.println(a.hashCode() == b.hashCode());  // true
        System.out.println(set.size());                    // 2
        System.out.println(set.contains(a));               // true
        System.out.println(set.contains(b));               // true
        System.out.println(set.remove(a));                 // true
        System.out.println(set.size());                    // 1
        System.out.println(set.contains(b));               // false
        System.out.println(set);                           // [Effective Java (2018)]
    }
}
