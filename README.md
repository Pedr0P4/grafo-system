# grafo-system
Trabalho da matéria de Grafos (DIM0549) da Universidade Federal do Rio Grande do Norte.

## Pré-requisitos
- **Java Development Kit (JDK)** instalado e configurado no `PATH` (verificado com OpenJDK 21).

## Estrutura do Projeto
- `src/Vertice.java`: representação dos vértices do grafo.
- `src/Aresta.java`: representação das arestas/arcos com peso.
- `src/Grafo.java`: implementação com Matriz de Adjacência (com sentinela `INFINITO` para grafos ponderados), Lista de Adjacência com pares `(vizinho, peso)`, BFS, DFS (recursiva e iterativa), Árvores Geradoras, Arborescência, `CustoCaminho`, `Relaxar`, Dijkstra (seleção linear e com `PriorityQueue`), Bellman-Ford (com parada antecipada e detecção de ciclo negativo alcançável) e Floyd-Warshall (todos os pares com matriz `prox` e detecção de ciclo negativo).
- `src/Main.java`: menu interativo principal (Lista de Exercícios, Aula 9 e Aula 12 — Grafos Ponderados com vértices `A..F`).
- `src/MainEstudoDirigido.java`: módulo dedicado às Etapas 1 a 9 do Estudo Dirigido (construção de grafos, BFS, DFS e Dijkstra).
- `src/MainDijkstra.java`: módulo executável dedicado ao Estudo Dirigido — Algoritmo de Dijkstra (Partes I a VII).
- `src/MainBellmanFord.java`: módulo executável dedicado ao Estudo Dirigido — Algoritmo de Bellman-Ford (Partes I a VII).
- `src/MainFloydWarshall.java`: módulo executável dedicado ao Estudo Dirigido — Algoritmo de Floyd-Warshall (Partes I a VII).

## Como Compilar e Executar

Na raiz do repositório (`grafo-system`), execute:

### 1. Compilar os arquivos Java
```bash
javac -encoding UTF-8 -d out src/*.java
```

### 2. Executar o programa principal (`Main`)
```bash
java -cp out Main
```

O menu principal oferece:
- **Opções 1 a 8:** Lista de Exercícios (Matriz, Lista, BFS, DFS Recursiva/Pilha, Questão 10 e Desafio Q13).
- **Opções 9 a 14:** Estudo Dirigido — Aula 9 (`EhArvore`, Árvores Geradoras BFS/DFS, comparação estrutural e Arborescência).
- **Opções 16 a 20:** Aula 12 — Grafos Ponderados (`A..F`), incluindo a demonstração completa (opção `16`), carga do grafo ponderado ou dirigido/ponderado na memória (`17` e `18`), cálculo passo a passo de `CustoCaminho` (`19`) e `Dijkstra` (`20`).

### 3. Executar o Estudo Dirigido (`MainEstudoDirigido`)
```bash
java -cp out MainEstudoDirigido
```

### 4. Executar o Estudo Dirigido de Dijkstra (`MainDijkstra`)
```bash
java -cp out MainDijkstra
```

### 5. Executar o Estudo Dirigido de Bellman-Ford (`MainBellmanFord`)
```bash
java -cp out MainBellmanFord
```
*(Opcional)* Para testar o desafio com outra origem (ex.: `C`):
```bash
java -cp out MainBellmanFord C
```

### 6. Executar o Estudo Dirigido de Floyd-Warshall (`MainFloydWarshall`)
```bash
java -cp out MainFloydWarshall
```

### Dica de codificação no terminal do Windows (PowerShell / CMD)
Caso acentos ou símbolos (`→`, `—`, `∞`) não sejam exibidos corretamente no terminal do Windows, configure o console para UTF-8 antes de executar:
```powershell
chcp 65001
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" -cp out Main
```
