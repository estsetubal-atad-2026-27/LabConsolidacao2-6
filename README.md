# ATAD 2026/27 · Laboratório de Consolidação (2-6)

| | |
|---|---|
| **Unidade curricular** | Algoritmos e Tipos Abstratos de Dados |
| **Semana** | 8 (consolidação) |
| **Duração** | 1 h 45 min |
| **Meio** | IntelliJ IDEA, JDK 21 (ou o disponível na sala) |
| **Conteúdo de suporte** | Blocos 2-6 (tópicos 5–21): complexidade, recursão, pesquisa, ordenação, objetos e mutabilidade |
| **Trabalho** | Individual ou em grupo de 2 (à escolha dos estudantes) |

> [!NOTE]
> Este laboratório consolida os blocos 2-6 (tópicos 5–21). Os **ADTs** (tópicos 22–26) são o tema do Lab 7.

> [!IMPORTANT]
> A **Parte 1 é exclusivamente de análise**: não há código dela no repositório. Os excertos estão no enunciado; se quiseres executá-los, copia-os para um projeto teu — não faz parte do repositório.

---

## 1. Objetivos

Este laboratório não introduz matéria nova. Serve para consolidar o seguinte:

1. **Complexidade** — contar operações e reconhecer O(n), O(n²) e O(log n);
2. **Recursividade** — implementar e analisar a **pesquisa binária recursiva**;
3. **Objetos e contratos** — usar `Comparable` e `Comparator` para ordenar e pesquisar;
4. **Mutabilidade** — ver o efeito de um `hashCode` que muda dentro de um `HashSet`.

> [!IMPORTANT]
> As respostas a todas as questões vão para `notas.md`. No decurso dos exercícios práticos, o método é sempre o mesmo: **prever antes de executar**.

---

## 2. O que é fornecido

```text
atad-lab2-6/
├── pom.xml
├── .gitignore
├── README.md
└── src/main/java/pt/estsetubal/atad/consolidacao/
    ├── pesquisa/
    │   └── PesquisaBinaria.java
    ├── objetos/
    │   ├── Livro.java
    │   ├── PorAno.java
    │   └── MainLivros.java
    └── mutabilidade/
        ├── LivroMutavel.java
        └── MainHashSet.java
```

| Ficheiro | Estado |
| --- | --- |
| `pesquisa/PesquisaBinaria.java` | esqueleto; completar `pesquisaBinaria` |
| `objetos/Livro.java` | classe imutável; completar `compareTo` (equals/hashCode fornecidos) |
| `objetos/PorAno.java` | comparador; completar `compare` |
| `objetos/MainLivros.java` | testes da Parte 3; **não alterar** |
| `mutabilidade/LivroMutavel.java` | classe mutável; completar `equals`/`hashCode` |
| `mutabilidade/MainHashSet.java` | testes da Parte 4; **não alterar** |

Cria o ficheiro `notas.md` na raiz do projeto.

---

## 3. Plano da sessão

| Parte | Tarefa | Tempo |
| :---: | --- | :---: |
| 1 | Clonar o projeto e prever complexidade | 30 min |
| 2 | Pesquisa binária recursiva | 25 min |
| 3 | Ordenação e pesquisa sobre objetos (`Livro`) | 15 min |
| 4 | Mutabilidade e `HashSet` | 25 min |
| 5 | Fecho | 10 min |

**Executar:** as Partes 2, 3 e 4 têm um `main`. 

---

## 4. Parte 1 — Clonar o projeto e prever (30 min)

1. Na página do repositório, clica em `<> Code` e copia o URL;
2. `File` → `New` → `Project from Version Control…`;
3. Escolhe a pasta e cola o URL;
4. Quando o IntelliJ perguntar, aceita o carregamento do projeto **Maven** a partir do `pom.xml`;
5. Confirma em `File` → `Project Structure` que a JDK é `>= 21`;
6. Cria `notas.md` na raiz.

**Não há código da Parte 1 no repositório.** Os métodos seguintes são para analisar; se quiseres testá-los, copia-os para um projeto teu.

### 4.1. Complexidade

```java
// 1. Contar combinações de elementos cuja soma é par
static int contarSomaPares(int[] a) {
    int c = 0;
    for (int i = 0; i < a.length; i++) {
        for (int j = i + 1; j < a.length; j++) {
            if ((a[i] + a[j]) % 2 == 0) {
                c++;
            }
        }
    }
    return c;
}

// 2. Recursão simples
static int enigma2(int n) {
    if (n <= 1) {
        return 0;
    }
    return 1 + enigma2(n / 2);
}

// 3. Recursão dupla (armadilha clássica)
static int enigma3(int n) {
    if (n <= 1) {
        return 1;
    }
    return enigma3(n / 2) + enigma3(n / 2);
}

// 4. Ciclos encadeados com saltos variáveis
static int enigma4(int[] a) {
    int total = 0;
    for (int i = 1; i <= a.length; i *= 2) {
        for (int j = 0; j < i; j++) {
            total += a[j];
        }
    }
    return total;
}

// 5. Operação escondida num tipo não-primitivo
static String enigma5(int n) {
    String s = "";
    for (int i = 0; i < n; i++) {
        s += "a";
    }
    return s;
}
```

**a)** Indica a complexidade temporal de `contarSomaPares`, em notação assimptótica, e justifica com a contagem de operações.

**b)** Escreve outra versão de `contarSomaPares` (algoritmo equivalente) que tenha complexidade temporal $O(n)$.

**c)** Quantas chamadas faz `enigma2(1)`, `enigma2(8)` e `enigma2(32)`? O que devolve este método? Qual a sua complexidade temporal?

**d)** Aparentemente, `enigma3` também divide o problema a meio em cada chamada, mas utiliza recursão binária. Justifica porque a sua complexidade **não é** $O(\log n)$.

**e)** Relativamente ao método `enigma4`, atende à seguinte "armadilha":
- O ciclo exterior aparenta ter complexidade $O(\log n)$. Confirma?
- O ciclo interior aparenta ter complexidade $O(n)$. Confirma?
- Isto resultaria numa complexidade aparente de $O(n \log n)$, mas a complexidade temporal é $O(n)$. Justifica.

**f)** Que complexidade temporal atribuis a `enigma5`? Se levares em conta o aspeto da **imutabilidade** do tipo `String`, a concatenação tem um custo "escondido". Justifica porque a complexidade é efetivamente $O(n^2)$.

---

## 5. Parte 2 — Pesquisa binária recursiva (25 min)

O array de teste está ordenado:

```java
int[] a = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
```

Completa o método em `pesquisa/PesquisaBinaria.java` (o *pseudo-código* está nos slides sobre *Recursividade*):

```java
static int pesquisaBinaria(int[] a, int chave, int esq, int dir) {
    chamadas++;
    // ...
}
```

O `main` procura as chaves `2`, `23`, `50` e `91`, e imprime o índice e o número de chamadas.

**a)** Implementa o método. Usa `esq > dir` como caso base e compara `a[meio]` com a chave.

**b)** Completa a tabela de traço para `23` e `50`.

| Chave | Chamada | `esq` | `dir` | `meio` | `a[meio]` | Decisão |
| :---: | :-----: | :---: | :---: | :----: | :-------: | ------- |
|  23   |    1    |   0   |   9   |        |           |         |
|  23   |    2    |       |       |        |           |         |
|  23   |    3    |       |       |        |           |         |
|  50   |    1    |   0   |   9   |        |           |         |
|  50   |    2    |       |       |        |           |         |
|  50   |    3    |       |       |        |           |         |
|  50   |    4    |       |       |        |           |         |
|  50   |    5    |       |       |        |           |         |

**c)** Quantas chamadas faz cada pesquisa? Qual é a profundidade máxima? Qual é a complexidade no melhor e no pior caso?

**d)** Relativamente ao que é apresentado no pseudo-código dos slides, o "meio" deve ser calculado, na prática, com `esq + (dir - esq) / 2` e não com `(esq + dir) / 2`.

- Estas duas expressões são matematicamente equivalentes? Testa para duas combinações de `(esq, dir)` para ajudar na resposta;
- O que pode correr mal com a segunda forma? Dica: pensa em **limites de representação**.

**e)** A pesquisa binária exige que o array esteja **ordenado**. O que acontece se não estiver? Testa com `{3, 1, 2}` e explica porque é que o resultado não é confiável.

**f)** Para 10 elementos, quantas comparações faz, no máximo, a pesquisa binária? E a pesquisa linear? Quando é que o custo de ordenar o array se justifica?

---

## 6. Parte 3 — Ordenação e pesquisa sobre objetos (15 min)

O `Livro` é **imutável**: `titulo` e `ano` são `final`; não há *setters*. A ordem natural é por **título**; `PorAno` é uma ordem externa por **ano**, com desempate por título.

Completa:

- `Livro.compareTo` — ordem natural por título;
- `PorAno.compare` — ano crescente; em caso de empate, por título.

O `MainLivros`:

```java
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
```

Saída esperada:

```text
[Clean Code (2008), Effective Java (2018), Refactoring (2018), The Pragmatic Programmer (1999)]
2
[The Pragmatic Programmer (1999), Clean Code (2008), Effective Java (2018), Refactoring (2018)]
```

**Responde:**

**a)** Porque é que a ordem natural é por título e não por ano? O que distingue `Comparable` de `Comparator`?

**b)** Porque é que `Arrays.binarySearch` exige que o array esteja ordenado **pelo mesmo critério**? O que aconteceria se procurássemos `Refactoring` depois de `Arrays.sort(livros, new PorAno())`?

**c)** O desempate do `PorAno` por título é necessário? O que mudaria na ordem dos livros de 2018 se não existisse?

**d)** `compareTo` por título devolve `0` para dois livros com o mesmo título e anos diferentes; `equals` por título+ano devolve `false`. O que acontece num `TreeSet<Livro>` e num `HashSet<Livro>`? Pesquisa que critérios estas implementações utilizam para decidir sobre *unicidade*. Compreende que escolher uma implementação de `Set` não é apenas uma decisão de desempenho: pode alterar a própria semântica do conjunto.

**e)** O `Arrays.sort` foi usado como caixa negra. O que é que isso significa para a análise do custo da ordenação?

---

## 7. Parte 4 — Mutabilidade e `HashSet` (25 min)

O `LivroMutavel` tem o mesmo `equals`/`hashCode` por título+ano que o `Livro`, mas o `ano` é mutável (`setAno`). Completa `equals` e `hashCode`.

O `MainHashSet`:

```java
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
```

**Responde:**

1. Porque é que `set.size()` é 2 logo após os dois `add`?
2. Depois de `b.setAno(2018)`, porque é que `a.equals(b)` e os hashes são iguais, mas o `set.size()` continua 2?
3. Porque é que `set.contains(b)` é `true` depois da mutação e `false` depois de `remove(a)`?
4. O que aconteceria se fosse `set.remove(b)` em vez de `set.remove(a)`?
5. Porque é que o `Livro` imutável da Parte 3 é uma chave segura e o `LivroMutavel` não? Como corrigir?
6. Qual é a diferença entre `HashSet` e `TreeSet` para o `Livro`, cujo `compareTo` é por título e o `equals` por título+ano?

---

## 8. Fecho (10 min)

- [ ] Sei justificar as complexidades de `contarSomaPares` e de `enigma2` a `enigma5`;
- [ ] `PesquisaBinaria` imprime `2 -> 0 (3 chamadas)`, `23 -> 5 (3 chamadas)`, `50 -> -1 (5 chamadas)` e `91 -> 9 (4 chamadas)`;
- [ ] Sei explicar as contagens e a diferença entre chamadas e profundidade;
- [ ] `MainLivros` produz as duas ordens e o índice `2`;
- [ ] Sei explicar o desempate do `PorAno` e a consistência `compareTo`/`equals`;
- [ ] `MainHashSet` mostra `2`, `false`, `false`, `true`, `true`, `2`, `true`, `true`, `true`, `1`, `false` e `[Effective Java (2018)]`;
- [ ] Sei explicar porque é que o `b` fica «perdido» no balde antigo;
- [ ] O `notas.md` tem as respostas a todas as questões deste enunciado.

---

## 9. Erros comuns

| Erro | Efeito | Como detetar |
| --- | --- | --- |
| `enigma3` tratado como O(log n) | ignora as duas chamadas por nível | recorrência 2T(n/2)+1 |
| `enigma4` tratado como O(n log n) | ignora a soma geométrica dos ciclos | 1+2+4+… ≤ 2n |
| `enigma5` tratado como O(n) | ignora a cópia da `String` em cada `+=` | n + (n-1) + … + 1 |
| `contarSomaPares` sem o ciclo interior | perde pares | O(n²) |
| `esq = meio` ou `dir = meio` | recursão infinita | `StackOverflowError` |
| Caso base `esq >= dir` | não testa o último elemento | procurar `91` |
| `dir = a.length` | índice fora do array | `ArrayIndexOutOfBoundsException` |
| `meio = (esq + dir) / 2` | overflow em arrays muito grandes | usar `esq + (dir - esq) / 2` |
| Array não ordenado | resultado indefinido | testar `{3, 1, 2}` |
| `compareTo`/`compare` sempre `0` ou com sinal trocado | ordem errada | comparar com a saída esperada |
| `Arrays.binarySearch` sobre outra ordenação | índice errado | ordenar por título antes de procurar por título |
| Mutar um objeto depois de o inserir no `HashSet` | `contains`/`remove` podem encontrar o objeto errado ou perdê-lo | `set.contains(b)` falso depois de `remove(a)` |
| `compareTo` por título e `equals` por título+ano | `TreeSet` e `HashSet` discordam | dois livros com o mesmo título e anos diferentes |

---

## 10. Extensão (se terminares antes)

Escreve uma versão **iterativa** da pesquisa binária e compara o número de iterações com o número de chamadas da versão recursiva, para as mesmas chaves.

Depois, procura um livro **por ano** com `Arrays.binarySearch(livros, chave, new PorAno())`, imediatamente após `Arrays.sort(livros, new PorAno())`. O que tem de ser verdade sobre a ordem e o comparador? 

---

## 11. Referências

- Slides dos blocos 2, 4, 5 e 6 — disponíveis no Moodle;
- Fichas 2 a 7 — disponíveis no Moodle;
- Documentação Java: [`Arrays`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html), [`HashSet`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashSet.html), [`Comparable`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Comparable.html), [`Comparator`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Comparator.html).
