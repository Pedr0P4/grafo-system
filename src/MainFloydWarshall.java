import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Classe principal separada para resolução completa do:
 * ESTUDO DIRIGIDO — ALGORITMO DE FLOYD-WARSHALL (adaptado para Java).
 *
 * Utiliza as classes Vertice, Aresta e Grafo do projeto, mantendo Main.java,
 * MainEstudoDirigido.java, MainDijkstra.java e MainBellmanFord.java intactas.
 */
public class MainFloydWarshall {

    private static final List<String> VERTICES_BASE = Arrays.asList("A", "B", "C", "D", "E", "F");

    private static final Object[][] ARESTAS_BASE = {
        {"A", "B", 4}, {"A", "C", 2}, {"C", "B", -1},
        {"B", "D", 2}, {"C", "D", 5}, {"D", "E", -2},
        {"E", "F", 3}, {"B", "F", 10}, {"C", "E", 7}
    };

    /**
     * Constrói o grafo direcionado ponderado para alimentar as matrizes dist e prox.
     */
    public static Grafo criarGrafo(List<String> vertices, Object[][] arestas) {
        Grafo grafo = new Grafo(vertices, true, true);
        for (Object[] aresta : arestas) {
            String u = (String) aresta[0];
            String v = (String) aresta[1];
            int peso = (Integer) aresta[2];
            grafo.adicionarArcoPonderado(u, v, peso);
        }
        return grafo;
    }

    public static Grafo criarGrafoBase() {
        return criarGrafo(VERTICES_BASE, ARESTAS_BASE);
    }

    private static String formatarRota(List<Vertice> caminho) {
        if (caminho.isEmpty()) {
            return "[] (inalcançável ou ciclo negativo)";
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

    private static void executarParteI(Grafo grafo, Grafo.ResultadoFloydWarshall res) {
        System.out.println("====================================================================");
        System.out.println("PARTE I — CRIAÇÃO DA MATRIZ DE ADJACÊNCIA PONDERADA (QUESTÃO 1)");
        System.out.println("====================================================================");

        System.out.println("Vértices: " + grafo.getVertices());
        System.out.println("Arcos   : " + grafo.getArestas());
        grafo.imprimirMatrizFloydWarshall("Matriz inicial D^(0) (6x6):", res.distInicial);

        System.out.println("\nResposta (Questão 1):");
        System.out.println("4) Por que as células dist[B][A] e dist[A][B] podem ser diferentes?");
        System.out.println("   Porque o grafo é DIRECIONADO: existe arco A -> B com peso 4 (logo dist[A][B] = 4),");
        System.out.println("   mas não há arco nem caminho de retorno de B para A (logo dist[B][A] = ∞).");
    }

    private static Grafo.ResultadoFloydWarshall executarParteII(Grafo grafo) {
        System.out.println("\n====================================================================");
        System.out.println("PARTE II — EXECUÇÃO DE FLOYD-WARSHALL PASSO A PASSO (QUESTÃO 2)");
        System.out.println("====================================================================");

        Grafo.ResultadoFloydWarshall res = grafo.floydWarshall(true);
        grafo.imprimirMatrizProxFloydWarshall("Matriz final de próximos passos (prox):", res.prox);
        System.out.println("\nCiclo negativo detectado na diagonal? " + (res.temCicloNegativo ? "Sim" : "Não"));
        return res;
    }

    private static void executarParteIII() {
        System.out.println("\n====================================================================");
        System.out.println("PARTE III — ACOMPANHAMENTO MANUAL DAS MATRIZES (QUESTÃO 3)");
        System.out.println("====================================================================");

        System.out.println("Matriz D^(B) (após considerar A e B como intermediários):");
        System.out.println("+-------+-----+-----+-----+-----+-----+-----+");
        System.out.println("| i \\ j |  A  |  B  |  C  |  D  |  E  |  F  |");
        System.out.println("+-------+-----+-----+-----+-----+-----+-----+");
        System.out.println("| A     |  0  |  4  |  2  |  6  |  ∞  |  14 |");
        System.out.println("| B     |  ∞  |  0  |  ∞  |  2  |  ∞  |  10 |");
        System.out.println("| C     |  ∞  | -1  |  0  |  1  |  7  |  9  |");
        System.out.println("| D     |  ∞  |  ∞  |  ∞  |  0  | -2  |  ∞  |");
        System.out.println("| E     |  ∞  |  ∞  |  ∞  |  ∞  |  0  |  3  |");
        System.out.println("| F     |  ∞  |  ∞  |  ∞  |  ∞  |  ∞  |  0  |");
        System.out.println("+-------+-----+-----+-----+-----+-----+-----+");

        System.out.println("\nMatriz final D^(F) (após todos os intermediários A, B, C, D, E, F):");
        System.out.println("+-------+-----+-----+-----+-----+-----+-----+");
        System.out.println("| i \\ j |  A  |  B  |  C  |  D  |  E  |  F  |");
        System.out.println("+-------+-----+-----+-----+-----+-----+-----+");
        System.out.println("| A     |  0  |  1  |  2  |  3  |  1  |  4  |");
        System.out.println("| B     |  ∞  |  0  |  ∞  |  2  |  0  |  3  |");
        System.out.println("| C     |  ∞  | -1  |  0  |  1  | -1  |  2  |");
        System.out.println("| D     |  ∞  |  ∞  |  ∞  |  0  | -2  |  1  |");
        System.out.println("| E     |  ∞  |  ∞  |  ∞  |  ∞  |  0  |  3  |");
        System.out.println("| F     |  ∞  |  ∞  |  ∞  |  ∞  |  ∞  |  0  |");
        System.out.println("+-------+-----+-----+-----+-----+-----+-----+");

        System.out.println("\nRespostas às perguntas da Questão 3:");
        System.out.println("10) Justifique a melhoria da distância A -> D ao permitir o intermediário B:");
        System.out.println("    Inicialmente dist[A][D] = ∞. Ao considerar k = B, os trechos A -> B (4)");
        System.out.println("    e B -> D (2) são finitos e somam 4 + 2 = 6 < ∞, atualizando dist[A][D] = 6.");
        System.out.println("11) Atualização que utiliza a aresta negativa D -> E (-2) e soma dos pesos:");
        System.out.println("    Na etapa k = D, o par A -> E passa de 9 para dist[A][D] + dist[D][E] = 3 + (-2) = 1");
        System.out.println("    (rota A -> C -> B -> D -> E com soma 2 + (-1) + 2 + (-2) = 1). Também B -> E passa");
        System.out.println("    de ∞ para 2 + (-2) = 0 e C -> E passa de 7 para 1 + (-2) = -1.");
        System.out.println("12) Custo mínimo A -> F e simetria da matriz final:");
        System.out.println("    O custo mínimo A -> F é 4. A matriz final NÃO é simétrica (por exemplo,");
        System.out.println("    dist[A][F] = 4, enquanto dist[F][A] = ∞), pois as arestas são orientadas.");
        System.out.println("13) Diagonal da matriz final e significado:");
        System.out.println("    Todos os elementos da diagonal principal são 0 (dist[v][v] = 0 para todo v),");
        System.out.println("    indicando que não existem ciclos de peso negativo no grafo.");
    }

    private static void executarParteIV(Grafo.ResultadoFloydWarshall res) {
        System.out.println("\n====================================================================");
        System.out.println("PARTE IV — RECONSTRUÇÃO DOS CAMINHOS MÍNIMOS (QUESTÃO 4)");
        System.out.println("====================================================================");

        String[][] consultas = {{"A", "F"}, {"A", "D"}, {"C", "F"}, {"F", "A"}};
        for (String[] par : consultas) {
            String orig = par[0];
            String dest = par[1];
            List<Vertice> rota = res.reconstruirCaminho(orig, dest);
            int custo = res.getDistancia(orig, dest);
            System.out.printf("Consulta %s -> %s: rota = %-30s | custo = %s%n",
                    orig, dest, formatarRota(rota), formatarCusto(custo));
        }

        System.out.println("\nResposta (Questão 4):");
        System.out.println("17) Diferença entre anterior[v] (Bellman-Ford) e prox[i][j] (Floyd-Warshall):");
        System.out.println("    - anterior[v] armazena o vértice imediatamente anterior a v na rota a partir");
        System.out.println("      de UMA origem fixa, reconstruindo o caminho de trás para frente (destino -> origem).");
        System.out.println("    - prox[i][j] é uma matriz para TODOS os pares e guarda o PRIMEIRO vértice após i");
        System.out.println("      no caminho mínimo até j, permitindo reconstruir a rota de frente para trás (i -> j).");
    }

    private static void executarTeste(int numero, String descricao, Grafo grafoTeste,
                                      String[][] consultas, String justificativa) {
        System.out.println("\n--- Teste " + numero + ": " + descricao + " ---");
        Grafo.ResultadoFloydWarshall res = grafoTeste.floydWarshall(false);
        grafoTeste.imprimirMatrizFloydWarshall("Matriz final (Teste " + numero + "):", res.dist);
        System.out.println("Ciclo negativo detectado na diagonal? " + (res.temCicloNegativo ? "SIM" : "Não"));

        if (res.temCicloNegativo) {
            StringBuilder diag = new StringBuilder();
            for (int v = 0; v < res.vertices.size(); v++) {
                if (res.dist[v][v] < 0) {
                    diag.append(res.vertices.get(v)).append("=").append(res.dist[v][v]).append(" ");
                }
            }
            System.out.println("Entradas negativas na diagonal: " + diag.toString().trim());
        }

        for (String[] par : consultas) {
            String orig = par[0];
            String dest = par[1];
            List<Vertice> rota = res.reconstruirCaminho(orig, dest);
            int custo = res.getDistancia(orig, dest);
            System.out.printf("  Consulta %s -> %s: rota = %-32s | custo = %s%n",
                    orig, dest, formatarRota(rota), formatarCusto(custo));
        }
        System.out.println("Justificativa: " + justificativa);
    }

    private static void executarParteVEVi() {
        System.out.println("\n====================================================================");
        System.out.println("PARTES V e VI — TESTES E ANÁLISE DOS RESULTADOS (QUESTÕES 5 e 6)");
        System.out.println("====================================================================");

        executarTeste(1, "Original; todos os pares e consulta A -> F",
                criarGrafoBase(), new String[][]{{"A", "F"}},
                "Matriz final completa com menor custo A -> F = 4 pela rota A -> C -> B -> D -> E -> F.");

        executarTeste(2, "Original; A -> A",
                criarGrafoBase(), new String[][]{{"A", "A"}},
                "Custo de um vértice para ele mesmo sem ciclo negativo é 0, com rota trivial [A].");

        executarTeste(3, "Original; F -> A",
                criarGrafoBase(), new String[][]{{"F", "A"}},
                "Não há arcos saindo de F; dist[F][A] permanece ∞ e reconstruirCaminho retorna [].");

        List<String> verticesComG = new ArrayList<>(VERTICES_BASE);
        verticesComG.add("G");
        Grafo grafoComG = criarGrafo(verticesComG, ARESTAS_BASE);
        executarTeste(4, "Acrescentar G isolado",
                grafoComG, new String[][]{{"A", "G"}, {"G", "F"}},
                "A linha e a coluna de G possuem 0 apenas em dist[G][G] e ∞ nos demais pares.");

        Grafo grafoCiclo = criarGrafoBase();
        grafoCiclo.adicionarArcoPonderado("E", "B", -5);
        executarTeste(5, "Adicionar E -> B com peso -5",
                grafoCiclo, new String[][]{{"A", "F"}},
                "O ciclo B -> D(2) -> E(-2) -> B(-5) gera soma negativa (-5), deixando dist[B][B], dist[D][D] e dist[E][E] negativos na diagonal.");

        Object[][] arestasAlteradas = new Object[ARESTAS_BASE.length][3];
        for (int i = 0; i < ARESTAS_BASE.length; i++) {
            arestasAlteradas[i] = Arrays.copyOf(ARESTAS_BASE[i], 3);
        }
        arestasAlteradas[0][2] = 1; // A -> B passa de 4 para 1
        Grafo grafoAb1 = criarGrafo(VERTICES_BASE, arestasAlteradas);
        executarTeste(6, "Alterar A -> B de 4 para 1",
                grafoAb1, new String[][]{{"A", "B"}, {"A", "F"}},
                "Com A -> B = 1, ir direto por A -> B iguala o custo 1 via C, mas melhora estritamente dist[A][B] apenas no início (1 == 2 + (-1), logo não troca via C); a rota A -> F passa a ser A -> B -> D -> E -> F mantendo custo mínimo 4.");

        System.out.println("\nRespostas às perguntas de análise da Questão 6:");
        System.out.println("19) Floyd-Warshall vs. Bellman-Ford quanto ao problema resolvido:");
        System.out.println("    Bellman-Ford resolve o problema de caminho mínimo de UMA única origem para");
        System.out.println("    todos os demais vértices (single-source). Floyd-Warshall resolve o problema");
        System.out.println("    para TODOS os pares de vértices simultaneamente (all-pairs).");
        System.out.println("20) Por que uma entrada negativa na diagonal indica ciclo negativo?");
        System.out.println("    Porque dist[v][v] representa o menor custo de sair de v e retornar ao próprio v.");
        System.out.println("    Se dist[v][v] < 0, existe um percurso fechado passando por v cuja soma de");
        System.out.println("    pesos é negativa — exatamente a definição de ciclo de peso negativo.");
        System.out.println("21) Complexidade temporal e espacial de Floyd-Warshall:");
        System.out.println("    - Temporal: O(|V|^3), devido aos três laços aninhados de tamanho |V| (k, i, j).");
        System.out.println("    - Espacial: O(|V|^2), para armazenar as matrizes n x n (dist e prox).");
    }

    private static void executarParteVII(Grafo grafo, Grafo.ResultadoFloydWarshall resFW) {
        System.out.println("\n====================================================================");
        System.out.println("PARTE VII — DESAFIO (OPCIONAL): TODAS AS ROTAS DE A E COMPARAÇÃO COM BELLMAN-FORD");
        System.out.println("====================================================================");

        Grafo.ResultadoBellmanFord resBF = grafo.bellmanFord("A", true, false);
        boolean todosCoincidem = true;

        System.out.println("Rotas mínimas a partir de A (via prox de Floyd-Warshall vs. Bellman-Ford):");
        for (Vertice dest : grafo.getVertices()) {
            List<Vertice> rotaFW = resFW.reconstruirCaminho(grafo.getVerticePorRotulo("A"), dest);
            int custoFW = resFW.getDistancia("A", dest.getRotulo());
            int custoBF = resBF.distancias.get(dest);
            boolean igual = (custoFW == custoBF);
            if (!igual) {
                todosCoincidem = false;
            }
            System.out.printf("  A -> %s | rota = %-25s | custo FW = %2s | custo BF = %2s | iguais? %s%n",
                    dest, formatarRota(rotaFW), formatarCusto(custoFW), formatarCusto(custoBF),
                    igual ? "Sim" : "Não");
        }

        System.out.println("\nTodos os custos coincidem entre Floyd-Warshall e Bellman-Ford? "
                + (todosCoincidem ? "Sim" : "Não"));
        System.out.println("Explicação:");
        System.out.println("  Quando não há ciclos negativos alcançáveis, o menor custo entre qualquer par");
        System.out.println("  (A, v) é matematicamente único e bem definido. Embora algoritmos distintos");
        System.out.println("  (programação dinâmica por intermediários no Floyd-Warshall vs. relaxamentos");
        System.out.println("  sucessivos de arestas no Bellman-Ford) explorem os caminhos em ordens diferentes,");
        System.out.println("  ambos convergem exatamente para o mesmo vetor de custos mínimos a partir de A.");
    }

    public static void main(String[] args) {
        Grafo grafoBase = criarGrafoBase();
        Grafo.ResultadoFloydWarshall resInicial = grafoBase.floydWarshall(false);
        executarParteI(grafoBase, resInicial);
        Grafo.ResultadoFloydWarshall resBase = executarParteII(grafoBase);
        executarParteIII();
        executarParteIV(resBase);
        executarParteVEVi();
        executarParteVII(grafoBase, resBase);
    }
}
