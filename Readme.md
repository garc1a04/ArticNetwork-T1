# Arctic Network

**Problema:** Arctic Network  
**Link:** https://open.kattis.com/problems/arcticnetwork  
**Grupo D**

## Integrantes
- **Bianca Oriá, Guilherme Garcia, Pedro Angelus**

## Linguagem

Java

## Como executar

### Pré-requisitos

- JDK 8 ou superior instalado

### Compilação

```bash
javac src/Main.java
```

### Execução

**Linux/macOS ou Windows (cmd):**
```bash
java -cp src Main < dados/entrada_do_problema.txt
```

**Windows (PowerShell):**
```powershell
Get-Content dados/entrada_do_problema.txt | java -cp src Main
```

### Formato da entrada

```
T
S P
x1 y1
x2 y2
...
```

Onde **T** é o número de casos de teste, **S** é o número de satélites disponíveis e **P** é o número de postos. Cada linha seguinte contém as coordenadas **(x, y)** de um posto.

### Exemplo

```
1
2 4
0 100
0 300
0 600
150 750
```

**Saída esperada:**
```
212.13
```

---

## Modelagem do problema como grafo ponderado

- **Vértices:** cada posto de observação é um vértice. Com **P** postos, o grafo tem **P** vértices.
- **Arestas:** o grafo é completo — existe uma aresta entre todo par de postos **(i, j)**.
- **Peso:** o peso de cada aresta é a distância euclidiana entre os dois postos.

O objetivo é conectar todos os **P** postos usando **S** satélites e rádios terrestres. Postos ligados por satélite não precisam de proximidade; postos ligados por rádio precisam estar dentro do alcance **D**. Ao distribuir **S** satélites entre os postos, formamos **S** componentes conectados via satélite. Dentro de cada componente, os postos são ligados por rádio. Para minimizar o alcance **D** necessário, devemos minimizar a maior aresta rádio usada.

A MST ordena as arestas por peso crescente e conecta todos os postos com custo mínimo. Com **S** satélites, podemos "cortar" as **S-1** arestas mais pesadas da MST, pois esses pares serão conectados via satélite. A resposta é o peso da **(P - S)**-ésima aresta da MST (a maior aresta que permanece como conexão rádio).

---

## Algoritmo utilizado

**Kruskal com Union-Find/DSU.**

1. Calcular todas as distâncias euclidianas entre pares de postos, criando um grafo completo ponderado.
2. Ordenar todas as arestas por peso crescente.
3. Aplicar Kruskal: adicionar arestas na ordem crescente, usando Union-Find para evitar ciclos, até conectar todos os vértices (**P - 1** arestas na MST).
4. A resposta é o peso da aresta de índice **(P - S - 1)** na MST (0-indexado), ou seja, a maior aresta rádio após reservar **S - 1** conexões satélite para as arestas mais pesadas.

### Papel do Union-Find/DSU

O Union-Find verifica, em tempo quase constante O(α(n)), se dois vértices já pertencem ao mesmo componente antes de adicionar uma aresta. Se pertencerem, a aresta formaria um ciclo e é descartada. Ao unir dois componentes distintos, a operação **union** os mescla por rank, mantendo a estrutura balanceada. Isso garante que o Kruskal construa uma árvore geradora sem ciclos de forma eficiente.

---

## Análise de complexidade

O grafo gerado é **completo**: **V** vértices (postos) produzem **E = V(V-1)/2** arestas. A análise considera apenas a lógica do algoritmo por caso de teste — o **while** externo de repetições (**T** casos) é uma convenção da plataforma e não faz parte da complexidade do algoritmo.

| Etapa | Complexidade |
|---|---|
| Construção do grafo completo | O(E) — percorre todos os pares de postos |
| Ordenação das arestas (Arrays.sort) | O(E log E) |
| Kruskal com Union-Find | O(E · α(V)) ≈ **O(E)** |
| Leitura da aresta resposta na MST | O(V) — percorre no máximo V−1 arestas |
| **Total** | **O(E log E)** — dominado pela ordenação |

Dado que **V ≤ 500** segundo o enunciado, o número máximo de arestas é **E = 500 × 499 / 2 = 124.750**, o que é tratável dentro dos limites de tempo e memória.

---

## Casos especiais

- **S ≥ P:** todos os postos podem ser conectados apenas por satélite, sem necessidade de rádio. O alcance mínimo seria 0. Na prática, o enunciado garante **S < P**, mas vale verificar.
- **S = 1:** nenhuma aresta da MST é "cortada" por satélite; a resposta é a aresta mais pesada da MST, ou seja, o maior peso entre as **P - 1**arestas.
- **P = 1:** apenas um posto, nenhuma conexão necessária. Saída: **0.00**.
- **Pesos iguais:** o algoritmo funciona corretamente, pois a escolha entre arestas de mesmo peso não altera o resultado final.

---

## Evidência de submissão aceita

![Accepted](evidencias/Captura%20de%20tela%202026-05-22%20194934.png)

PDF completo da submissão disponível em: [`evidencias/Submission 19734413 - Kattis, Kattis.pdf`](evidencias/Submission%2019734413%20–%20Kattis%2C%20Kattis.pdf)
