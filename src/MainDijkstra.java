import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Classe principal separada para resolução completa do:
 * ESTUDO DIRIGIDO — ALGORITMO DE DIJKSTRA (adaptado para Java).
 *
 * Utiliza as classes Vertice, Aresta e Grafo do projeto, mantendo Main.java e
 * MainEstudoDirigido.java intactas.
 */
public class MainDijkstra {

    private static final List<String> VERTICES_BASE = Arrays.asList("A", "B", "C", "D", "E", "F");

    private static final Object[][] ARESTAS_BASE = {
        {"A", "B", 4}, {"A", "C", 2}, {"B", "C", 1},
        {"B", "D", 5}, {"C", "D", 8}, {"C", "E", 10},
        {"D", "E", 2}, {"D", "F", 6}, {"E", "F", 3}
    };

    /**
     * Equivalente à função criar_grafo(vertices, arestas) do Estudo Dirigido.
     * Cria a estrutura de grafo ponderado (lista de adjacência) e registra todas as arestas.
     */
    public static Grafo criarGrafo(List<String> vertices, Object[][] arestas, boolean direcionado) {
        Grafo grafo = new Grafo(vertices, direcionado, true);
        for (Object[] aresta : arestas) {
            String u = (String) aresta[0];
            String v = (String) aresta[1];
            int peso = (Integer) aresta[2];
            if (direcionado) {
                grafo.adicionarArcoPonderado(u, v, peso);
            } else {
                grafo.adicionarArestaPonderada(u, v, peso);
            }
        }
        return grafo;
    }

    public static Grafo criarGrafoBase() {
        return criarGrafo(VERTICES_BASE, ARESTAS_BASE, false);
    }

    private static String formatarRota(List<Vertice> caminho) {
        if (caminho.isEmpty()) {
            return "[] (inalcançável)";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < caminho.size(); i++) {
            sb.append(caminho.get(i));
            if (i < caminho.size() - 1) {
                sb.append(" -> ");
            }
        }
        return sb.toString();
    }

    private static String formatarCusto(int custo) {
        return (custo == Grafo.INFINITO) ? "∞" : String.valueOf(custo);
    }

    private static void executarParteI() {
        System.out.println("====================================================================");
        System.out.println("PARTE I — CRIAÇÃO DO GRAFO EM LISTA DE ADJACÊNCIA (QUESTÃO 1)");
        System.out.println("====================================================================");

        Grafo grafo = criarGrafoBase();
        System.out.println("Quantidade de vértices: " + grafo.getNumVertices());
        System.out.println("Quantidade de arestas : " + grafo.getQuantidadeArestas());
        grafo.conferirRepresentacao();

        System.out.println("\nConferência de bidirecionalidade: "
                + (grafo.isBidirecional() ? "OK — todas as arestas aparecem nos dois sentidos." : "Falha."));

        System.out.println("\nResposta (Questão 1 — grafo direcionado):");
        System.out.println("  Se o grafo fosse direcionado, cada arco (u, v, peso) seria inserido apenas");
        System.out.println("  na lista de adjacência de u: adicionar (v, peso) em lista[u], removendo a");
        System.out.println("  inserção de retorno (u, peso) em lista[v].");
    }

    private static Grafo.ResultadoDijkstra executarParteII(Grafo grafo) {
        System.out.println("\n====================================================================");
        System.out.println("PARTE II — EXECUÇÃO DE DIJKSTRA COM SELEÇÃO LINEAR (QUESTÃO 2)");
        System.out.println("====================================================================");
        Grafo.ResultadoDijkstra resultado = grafo.dijkstra("A", true);
        System.out.println("\nOrdem dos vértices processados: " + resultado.ordemProcessados);
        System.out.println("Distâncias finais : " + grafo.formatarDistancias(resultado.distancias));
        System.out.println("Predecessores     : " + grafo.formatarPredecessores(resultado.predecessores));
        return resultado;
    }

    private static void executarParteIII() {
        System.out.println("\n====================================================================");
        System.out.println("PARTE III — ACOMPANHAMENTO MANUAL (QUESTÃO 3)");
        System.out.println("====================================================================");

        System.out.println("Tabela de distâncias (origem A):");
        System.out.println("+---------+-------------------+------+------+------+------+------+------+");
        System.out.println("| Etapa   | Vértice escolhido | d(A) | d(B) | d(C) | d(D) | d(E) | d(F) |");
        System.out.println("+---------+-------------------+------+------+------+------+------+------+");
        System.out.println("| Inicial | –                 |  0   |  ∞   |  ∞   |  ∞   |  ∞   |  ∞   |");
        System.out.println("| 1       | A                 |  0   |  4   |  2   |  ∞   |  ∞   |  ∞   |");
        System.out.println("| 2       | C                 |  0   |  3   |  2   |  10  |  12  |  ∞   |");
        System.out.println("| 3       | B                 |  0   |  3   |  2   |  8   |  12  |  ∞   |");
        System.out.println("| 4       | D                 |  0   |  3   |  2   |  8   |  10  |  14  |");
        System.out.println("| 5       | E                 |  0   |  3   |  2   |  8   |  10  |  13  |");
        System.out.println("| 6       | F                 |  0   |  3   |  2   |  8   |  10  |  13  |");
        System.out.println("+---------+-------------------+------+------+------+------+------+------+");

        System.out.println("\nVetor de predecessores (anterior):");
        System.out.println("+---------+-------------+-------------+-------------+-------------+-------------+");
        System.out.println("| Momento | anterior[B] | anterior[C] | anterior[D] | anterior[E] | anterior[F] |");
        System.out.println("+---------+-------------+-------------+-------------+-------------+-------------+");
        System.out.println("| Após A  | A           | A           | –           | –           | –           |");
        System.out.println("| Após C  | C           | A           | C           | C           | –           |");
        System.out.println("| Final   | C           | A           | B           | D           | E           |");
        System.out.println("+---------+-------------+-------------+-------------+-------------+-------------+");

        System.out.println("\nRespostas às perguntas da Questão 3:");
        System.out.println("1) Por que a distância de B muda de 4 para 3?");
        System.out.println("   Porque na Iteração 2 (vértice C, d(C)=2), o caminho passando por C até B");
        System.out.println("   tem custo 2 + 1 = 3, que é estritamente menor que o custo direto A—B = 4.");
        System.out.println("2) Em qual iteração a distância provisória de F é melhorada?");
        System.out.println("   F recebe distância provisória 14 na Iteração 4 (via D: 8 + 6 = 14) e é");
        System.out.println("   melhorada na Iteração 5 (via E: 10 + 3 = 13 < 14).");
        System.out.println("3) Alguma distância já definida é alterada? Justifique.");
        System.out.println("   Não. Como todas as arestas possuem pesos não negativos (>= 0), qualquer");
        System.out.println("   caminho alternativo que passe por outro vértice não visitado terá custo");
        System.out.println("   maior ou igual à menor distância escolhida naquela iteração; logo, quando");
        System.out.println("   um vértice u é marcado como visitado, sua distância já é ótima e definitiva.");
    }

    private static void executarParteIV(Grafo grafo, Grafo.ResultadoDijkstra resultado) {
        System.out.println("\n====================================================================");
        System.out.println("PARTE IV — RECONSTRUÇÃO DO CAMINHO MÍNIMO (QUESTÃO 4)");
        System.out.println("====================================================================");

        String[] destinos = {"F", "B", "D", "E"};
        for (String dest : destinos) {
            Vertice vDest = grafo.getVerticePorRotulo(dest);
            List<Vertice> rota = resultado.reconstruirCaminho(vDest);
            int custo = resultado.distancias.get(vDest);
            System.out.printf("Destino %s: rota = %-25s | custo total = %s | arestas = %d%n",
                    dest, formatarRota(rota), formatarCusto(custo), Math.max(0, rota.size() - 1));
        }

        System.out.println("\nResposta (Questão 4 — custo da rota vs. número de arestas):");
        System.out.println("  O número de arestas conta apenas quantos saltos/ligações existem no caminho");
        System.out.println("  (métrica minimizada pela BFS). Já o custo de uma rota em grafo ponderado é a");
        System.out.println("  soma dos pesos das arestas percorridas. No grafo-base, a rota mínima A -> F");
        System.out.println("  possui 5 arestas (A->C->B->D->E->F), mas custo total 13, menor que rotas");
        System.out.println("  com apenas 3 arestas como A->B->D->F (custo 15) ou A->C->D->F (custo 16).");
    }

    private static void executarTeste(int numero, String descricao, Grafo grafoTeste,
                                      String origem, String destino, String justificativa) {
        System.out.println("\n--- Teste " + numero + ": " + descricao + " ---");
        Grafo.ResultadoDijkstra res = grafoTeste.dijkstra(origem, false);
        Vertice vDest = grafoTeste.getVerticePorRotulo(destino);
        List<Vertice> rota = res.reconstruirCaminho(vDest);
        int custo = res.distancias.get(vDest);

        System.out.println("Vértices processados em ordem: " + res.ordemProcessados);
        System.out.println("Distâncias finais: " + grafoTeste.formatarDistancias(res.distancias));
        System.out.println("Predecessores    : " + grafoTeste.formatarPredecessores(res.predecessores));
        System.out.println("Rota " + origem + " -> " + destino + ": " + formatarRota(rota)
                + " | Custo: " + formatarCusto(custo));
        System.out.println("Justificativa: " + justificativa);
    }

    private static void executarParteVEVi() {
        System.out.println("\n====================================================================");
        System.out.println("PARTES V e VI — PROGRAMA INTEGRADO, TESTES E ANÁLISE (QUESTÕES 5 e 6)");
        System.out.println("====================================================================");

        executarTeste(1, "Original; A -> F",
                criarGrafoBase(), "A", "F",
                "Reproduz o exemplo principal: A->C->B->D->E->F possui soma mínima 2+1+5+2+3 = 13.");

        executarTeste(2, "Original; A -> A",
                criarGrafoBase(), "A", "A",
                "A origem tem distância inicial 0 e predecessor NULO, resultando em rota [A] e custo 0.");

        executarTeste(3, "Original; A -> D",
                criarGrafoBase(), "A", "D",
                "Rota A->C->B->D tem custo 2+1+5 = 8, melhor que A->B->D (9) e A->C->D (10).");

        List<String> verticesComG = new ArrayList<>(VERTICES_BASE);
        verticesComG.add("G");
        Grafo grafoComG = criarGrafo(verticesComG, ARESTAS_BASE, false);
        executarTeste(4, "Vértice G isolado; A -> G",
                grafoComG, "A", "G",
                "G não possui arestas incidentes; permanece inalcançável (distância ∞) e retorna rota [].");

        Object[][] arestasModificadas = new Object[ARESTAS_BASE.length][3];
        for (int i = 0; i < ARESTAS_BASE.length; i++) {
            arestasModificadas[i] = Arrays.copyOf(ARESTAS_BASE[i], 3);
        }
        arestasModificadas[0][2] = 1; // A—B passa de 4 para 1
        Grafo grafoPesoAlterado = criarGrafo(VERTICES_BASE, arestasModificadas, false);
        executarTeste(5, "Peso A—B alterado de 4 para 1; A -> F",
                grafoPesoAlterado, "A", "F",
                "Com A—B = 1, ir direto a B custa 1 (antes 3 via C), mudando a rota ótima para A->B->D->E->F (custo 11).");

        System.out.println("\nRespostas às perguntas de análise da Questão 6:");
        System.out.println("1) BFS vs. Dijkstra: por que a BFS pode encontrar outra rota até F?");
        System.out.println("   A BFS ignora os pesos das arestas e minimiza a quantidade de arestas (níveis).");
        System.out.println("   Assim, ela encontraria uma rota com 3 arestas (A->B->D->F, custo 15, ou");
        System.out.println("   A->C->D->F, custo 16), enquanto Dijkstra encontra A->C->B->D->E->F (5 arestas, custo 13).");
        System.out.println("2) Por que não aplicar Dijkstra a grafos com pesos negativos?");
        System.out.println("   Porque o algoritmo assume que, ao escolher o vértice não visitado de menor");
        System.out.println("   distância, nenhum caminho futuro poderá reduzi-la. Uma aresta negativa poderia");
        System.out.println("   criar um caminho mais curto para um vértice já marcado como visitado (definido),");
        System.out.println("   invalidando a escolha gulosa.");
        System.out.println("3) Complexidade assintótica (seleção linear vs. fila de prioridade):");
        System.out.println("   - Seleção linear: cada uma das |V| iterações percorre até |V| vértices para achar");
        System.out.println("     o mínimo (O(|V|^2)) e examina as arestas incidentes (O(|E|)), totalizando O(|V|^2 + |E|) = O(|V|^2).");
        System.out.println("   - Fila de prioridade (PriorityQueue / heapq): a extração do mínimo e as atualizações");
        System.out.println("     custam O(log |V|), reduzindo a complexidade para O((|V| + |E|) log |V|), muito");
        System.out.println("     mais eficiente em grafos esparsos.");
    }

    private static void executarParteVII() {
        System.out.println("\n====================================================================");
        System.out.println("PARTE VII — DESAFIO (OPCIONAL): GRAFO DIRECIONADO E PRIORITY QUEUE");
        System.out.println("====================================================================");

        Grafo grafoBase = criarGrafoBase();
        Grafo.ResultadoDijkstra resLinear = grafoBase.dijkstra("A", false);
        Grafo.ResultadoDijkstra resHeap = grafoBase.dijkstraComHeap("A", false);
        Vertice fBase = grafoBase.getVerticePorRotulo("F");

        System.out.println("[1] Comparação no grafo-base não direcionado (origem A):");
        System.out.println("  Linear -> processados: " + resLinear.ordemProcessados
                + " | distâncias: " + grafoBase.formatarDistancias(resLinear.distancias)
                + " | rota A->F: " + formatarRota(resLinear.reconstruirCaminho(fBase)));
        System.out.println("  Heap   -> processados: " + resHeap.ordemProcessados
                + " | distâncias: " + grafoBase.formatarDistancias(resHeap.distancias)
                + " | rota A->F: " + formatarRota(resHeap.reconstruirCaminho(fBase)));
        System.out.println("  Resultados idênticos? "
                + (resLinear.distancias.equals(resHeap.distancias)
                && resLinear.predecessores.equals(resHeap.predecessores) ? "Sim" : "Não"));

        Object[][] arcosDirecionados = {
            {"A", "B", 4}, {"A", "C", 2}, {"C", "B", 1},
            {"B", "D", 5}, {"D", "C", 8}, {"C", "E", 10},
            {"E", "D", 2}, {"D", "F", 6}, {"E", "F", 3}
        };
        Grafo digrafo = criarGrafo(VERTICES_BASE, arcosDirecionados, true);
        System.out.println("\n[2] Grafo DIRECIONADO ponderado (apenas arcos u -> v):");
        digrafo.conferirRepresentacao();

        Grafo.ResultadoDijkstra resDirLinear = digrafo.dijkstra("A", false);
        Grafo.ResultadoDijkstra resDirHeap = digrafo.dijkstraComHeap("A", false);
        Vertice fDir = digrafo.getVerticePorRotulo("F");

        System.out.println("\n  Execução Linear -> processados: " + resDirLinear.ordemProcessados);
        System.out.println("    Distâncias: " + digrafo.formatarDistancias(resDirLinear.distancias));
        System.out.println("    Rota A->F : " + formatarRota(resDirLinear.reconstruirCaminho(fDir))
                + " (custo " + formatarCusto(resDirLinear.distancias.get(fDir)) + ")");

        System.out.println("  Execução Heap   -> processados: " + resDirHeap.ordemProcessados);
        System.out.println("    Distâncias: " + digrafo.formatarDistancias(resDirHeap.distancias));
        System.out.println("    Rota A->F : " + formatarRota(resDirHeap.reconstruirCaminho(fDir))
                + " (custo " + formatarCusto(resDirHeap.distancias.get(fDir)) + ")");
        System.out.println("\n  Observação: sem o arco D->E (existe apenas E->D), a rota A->F muda");
        System.out.println("  para A->C->B->D->F com custo 14 (em vez de 13 via E), mostrando como");
        System.out.println("  a orientação dos arcos restringe os caminhos possíveis.");
    }

    public static void main(String[] args) {
        executarParteI();
        Grafo grafoBase = criarGrafoBase();
        Grafo.ResultadoDijkstra resultadoBase = executarParteII(grafoBase);
        executarParteIII();
        executarParteIV(grafoBase, resultadoBase);
        executarParteVEVi();
        executarParteVII();
    }
}
