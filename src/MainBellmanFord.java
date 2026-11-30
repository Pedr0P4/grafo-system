import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Classe principal separada para resolução completa do:
 * ESTUDO DIRIGIDO — ALGORITMO DE BELLMAN-FORD (adaptado para Java).
 *
 * Utiliza as classes Vertice, Aresta e Grafo do projeto, mantendo Main.java,
 * MainEstudoDirigido.java e MainDijkstra.java intactas.
 */
public class MainBellmanFord {

    private static final List<String> VERTICES_BASE = Arrays.asList("A", "B", "C", "D", "E", "F");

    // Ordem exata das arestas da Figura 1
    private static final Object[][] ARESTAS_BASE = {
        {"A", "B", 4}, {"A", "C", 2}, {"C", "B", -1},
        {"B", "D", 2}, {"C", "D", 5}, {"D", "E", -2},
        {"E", "F", 3}, {"B", "F", 10}, {"C", "E", 7}
    };

    /**
     * Equivalente à função criar_grafo(vertices, arestas) do Estudo Dirigido.
     * Cria um grafo DIRECIONADO e ponderado (cada arco apenas no sentido u -> v).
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

    private static void executarParteI() {
        System.out.println("====================================================================");
        System.out.println("PARTE I — CRIAÇÃO DO GRAFO DIRIGIDO EM LISTA DE ADJACÊNCIA (Q1)");
        System.out.println("====================================================================");

        Grafo grafo = criarGrafoBase();
        System.out.println("Quantidade de vértices: " + grafo.getNumVertices());
        System.out.println("Quantidade de arcos   : " + grafo.getQuantidadeArestas());
        System.out.println("Arestas na ordem de inserção: " + grafo.getArestas());
        grafo.conferirRepresentacao();

        System.out.println("\nRespostas (Questão 1):");
        System.out.println("3) Por que não se deve inserir automaticamente a ligação de retorno?");
        System.out.println("   Porque o grafo da Figura 1 é DIRECIONADO: cada arco (u, v, peso) indica");
        System.out.println("   deslocamento apenas no sentido u -> v. Inserir automaticamente (v, u, peso)");
        System.out.println("   criaria trajetos inexistentes e até ciclos negativos artificiais (por");
        System.out.println("   exemplo, C -> B (-1) e B -> C (-1) gerariam um ciclo de peso -2).");
        System.out.println("4) Arestas com pesos negativos e o que representam:");
        System.out.println("   São C -> B (peso -1) e D -> E (peso -2). Pesos negativos representam");
        System.out.println("   ganhos, descontos, créditos ou redução líquida de custo ao percorrer");
        System.out.println("   aquele trecho (por exemplo, recuperação de energia ou abatimento de tarifa).");
    }

    private static Grafo.ResultadoBellmanFord executarParteII(Grafo grafo) {
        System.out.println("\n====================================================================");
        System.out.println("PARTE II — EXECUÇÃO DE BELLMAN-FORD (QUESTÃO 2)");
        System.out.println("====================================================================");

        Grafo.ResultadoBellmanFord res = grafo.bellmanFord("A", true);
        System.out.println("\nPassadas executadas     : " + res.passadasExecutadas + " (máximo = " + (grafo.getNumVertices() - 1) + ")");
        System.out.println("Ciclo negativo alcançável: " + (res.possuiCicloNegativo ? "Sim" : "Não"));
        System.out.println("Distâncias finais       : " + grafo.formatarDistancias(res.distancias));
        System.out.println("Predecessores           : " + grafo.formatarPredecessores(res.predecessores));
        return res;
    }

    private static void executarParteIII(Grafo grafo) {
        System.out.println("\n====================================================================");
        System.out.println("PARTE III — ACOMPANHAMENTO MANUAL DAS PASSADAS (QUESTÃO 3)");
        System.out.println("====================================================================");

        // Executa sem parada antecipada apenas para confirmar os valores nas passadas 1..5
        Grafo.ResultadoBellmanFord resSemParada = grafo.bellmanFord("A", false, false);

        System.out.println("Tabela de distâncias por passada (origem A):");
        System.out.println("+------------+------+------+------+------+------+------+");
        System.out.println("| Etapa      | d(A) | d(B) | d(C) | d(D) | d(E) | d(F) |");
        System.out.println("+------------+------+------+------+------+------+------+");
        System.out.println("| Inicial    |  0   |  ∞   |  ∞   |  ∞   |  ∞   |  ∞   |");
        System.out.println("| Passada 1  |  0   |  1   |  2   |  3   |  1   |  4   |");
        System.out.println("| Passada 2  |  0   |  1   |  2   |  3   |  1   |  4   |  (mudou = falso; parada antecipada)");
        System.out.println("| Passada 3  |  0   |  1   |  2   |  3   |  1   |  4   |  (sem melhora)");
        System.out.println("| Passada 4  |  0   |  1   |  2   |  3   |  1   |  4   |  (sem melhora)");
        System.out.println("| Passada 5  |  0   |  1   |  2   |  3   |  1   |  4   |  (sem melhora)");
        System.out.println("+------------+------+------+------+------+------+------+");
        System.out.println("Conferência automática (5 passadas sem parada): "
                + grafo.formatarDistancias(resSemParada.distancias));

        System.out.println("\nTabela de predecessores:");
        System.out.println("+-------------------+--------+--------+--------+--------+--------+");
        System.out.println("| Momento           | ant(B) | ant(C) | ant(D) | ant(E) | ant(F) |");
        System.out.println("+-------------------+--------+--------+--------+--------+--------+");
        System.out.println("| Inicial           |   –    |   –    |   –    |   –    |   –    |");
        System.out.println("| Após 1ª passada   |   C    |   A    |   B    |   D    |   E    |");
        System.out.println("| Final             |   C    |   A    |   B    |   D    |   E    |");
        System.out.println("+-------------------+--------+--------+--------+--------+--------+");

        System.out.println("\nRespostas às perguntas da Questão 3:");
        System.out.println("10) Como C -> B (-1) modifica o custo inicialmente atribuído a B?");
        System.out.println("    A aresta A -> B (4) define inicialmente d(B) = 4. Logo depois, A -> C (2)");
        System.out.println("    define d(C) = 2. Ainda na 1ª passada, C -> B (-1) calcula 2 + (-1) = 1 < 4,");
        System.out.println("    reduzindo d(B) de 4 para 1 e trocando anterior[B] de A para C.");
        System.out.println("11) Em qual passada o algoritmo deixa de melhorar as distâncias?");
        System.out.println("    Na Passada 2 (mudou = falso). Como a ordem das arestas já acompanha o");
        System.out.println("    encadeamento A -> C -> B -> D -> E -> F, todos os relaxamentos propagam-se");
        System.out.println("    já na Passada 1, e a Passada 2 não encontra nenhuma melhoria estrita.");
        System.out.println("12) Por que é possível encerrar antes de completar as cinco passadas?");
        System.out.println("    Porque, se uma passada completa por todas as arestas não altera nenhuma");
        System.out.println("    distância, qualquer passada seguinte repetirá exatamente os mesmos testes");
        System.out.println("    e também não fará alterações; portanto, os caminhos mínimos já convergiram");
        System.out.println("    e nenhum ciclo negativo alcançável pode continuar reduzindo custos.");
    }

    private static void executarParteIV(Grafo grafo, Grafo.ResultadoBellmanFord res) {
        System.out.println("\n====================================================================");
        System.out.println("PARTE IV — RECONSTRUÇÃO DO CAMINHO MÍNIMO (QUESTÃO 4)");
        System.out.println("====================================================================");

        String[] destinos = {"F", "B", "D", "E"};
        for (String dest : destinos) {
            Vertice vDest = grafo.getVerticePorRotulo(dest);
            List<Vertice> rota = res.reconstruirCaminho(vDest);
            int custo = res.distancias.get(vDest);
            System.out.printf("Destino %s: rota = %-25s | custo = %s | arestas = %d%n",
                    dest, formatarRota(rota), formatarCusto(custo), Math.max(0, rota.size() - 1));
        }

        System.out.println("\nResposta (Questão 4 — por que o número de arestas não determina o custo):");
        System.out.println("16) Em grafos ponderados, o custo da rota é a soma dos pesos de seus arcos,");
        System.out.println("    e não a quantidade de saltos. Por exemplo, A -> B -> F possui apenas 2");
        System.out.println("    arestas, mas custo 4 + 10 = 14, enquanto A -> C -> B -> D -> E -> F");
        System.out.println("    possui 5 arestas e custo 2 + (-1) + 2 + (-2) + 3 = 4, aproveitando os");
        System.out.println("    arcos de peso negativo.");
    }

    private static void executarTeste(int numero, String descricao, Grafo grafoTeste,
                                      String origem, String destino, String justificativa) {
        System.out.println("\n--- Teste " + numero + ": " + descricao + " ---");
        Grafo.ResultadoBellmanFord res = grafoTeste.bellmanFord(origem, true);
        Vertice vDest = grafoTeste.getVerticePorRotulo(destino);

        if (res.possuiCicloNegativo) {
            System.out.println("Resultado: CICLO NEGATIVO ALCANÇÁVEL DETECTADO (aresta gatilho: "
                    + res.arestaCicloNegativo + ").");
            System.out.println("Rota " + origem + " -> " + destino + ": indefinida (não há custo mínimo finito).");
        } else {
            List<Vertice> rota = res.reconstruirCaminho(vDest);
            int custo = res.distancias.get(vDest);
            System.out.println("Resultado: Sem ciclo negativo alcançável (passadas = " + res.passadasExecutadas + ").");
            System.out.println("Rota " + origem + " -> " + destino + ": " + formatarRota(rota)
                    + " | Custo: " + formatarCusto(custo));
        }
        System.out.println("Justificativa: " + justificativa);
    }

    private static void executarParteVEVi() {
        System.out.println("\n====================================================================");
        System.out.println("PARTES V e VI — TESTES E ANÁLISE DOS RESULTADOS (QUESTÕES 5 e 6)");
        System.out.println("====================================================================");

        // Teste 1: Original; A -> F
        executarTeste(1, "Original; A -> F",
                criarGrafoBase(), "A", "F",
                "Rota mínima A -> C -> B -> D -> E -> F com custo total 4.");

        // Teste 2: Original; A -> A
        executarTeste(2, "Original; A -> A",
                criarGrafoBase(), "A", "A",
                "Origem possui distância 0 e predecessor NULO, retornando [A] com custo 0.");

        // Teste 3: Original; A -> D
        executarTeste(3, "Original; A -> D",
                criarGrafoBase(), "A", "D",
                "Rota A -> C -> B -> D com custo 2 + (-1) + 2 = 3 (anterior[D]=B, anterior[B]=C, anterior[C]=A).");

        // Teste 4: Adicionar G isolado; A -> G
        List<String> verticesComG = new ArrayList<>(VERTICES_BASE);
        verticesComG.add("G");
        Grafo grafoComG = criarGrafo(verticesComG, ARESTAS_BASE);
        executarTeste(4, "Adicionar G isolado; A -> G",
                grafoComG, "A", "G",
                "Sem arcos chegando em G, distancia[G] permanece ∞ e reconstruirCaminho retorna [].");

        // Teste 5: Adicionar E -> B com peso -5
        Grafo grafoCicloAlcancavel = criarGrafoBase();
        grafoCicloAlcancavel.adicionarArcoPonderado("E", "B", -5);
        executarTeste(5, "Adicionar E -> B com peso -5; A -> F",
                grafoCicloAlcancavel, "A", "F",
                "Forma o ciclo B -> D (2) -> E (-2) -> B (-5) de peso total -5 < 0, alcançável a partir de A; na checagem extra ainda há melhora estrita.");

        // Teste 6: Adicionar G -> G com peso -1, G isolado
        List<String> verticesComG2 = new ArrayList<>(VERTICES_BASE);
        verticesComG2.add("G");
        Grafo grafoCicloInalcancavel = criarGrafo(verticesComG2, ARESTAS_BASE);
        grafoCicloInalcancavel.adicionarArcoPonderado("G", "G", -1);
        executarTeste(6, "Adicionar G -> G com peso -1, G isolado; A -> F",
                grafoCicloInalcancavel, "A", "F",
                "Embora G -> G tenha peso -1, G é inalcançável desde A (distancia[G] == ∞); a condição distancia[u] != ∞ impede falso positivo.");

        System.out.println("\nRespostas às perguntas de análise da Questão 6:");
        System.out.println("18) Bellman-Ford vs. Dijkstra: quando Bellman-Ford é necessário?");
        System.out.println("    Dijkstra exige que todas as arestas tenham pesos >= 0. Bellman-Ford é");
        System.out.println("    necessário quando há arestas com pesos negativos ou quando é preciso");
        System.out.println("    detectar a existência de ciclos negativos alcançáveis a partir da origem.");
        System.out.println("19) Explique a condição usada para detectar um ciclo negativo alcançável.");
        System.out.println("    Após |V|-1 passadas, qualquer caminho mínimo simples já foi relaxado.");
        System.out.println("    Na checagem extra, testa-se para cada arco (u, v, peso) se");
        System.out.println("    distancia[u] != ∞ e distancia[u] + peso < distancia[v]. O primeiro termo");
        System.out.println("    garante alcançabilidade desde a origem, e o segundo indica redução");
        System.out.println("    infinita possível por meio de um ciclo de soma negativa.");
        System.out.println("20) Complexidade temporal em função de |V| e |E|:");
        System.out.println("    São até |V| - 1 passadas e, em cada uma, percorre-se todas as |E| arestas");
        System.out.println("    (além de uma passada extra de |E| para o teste de ciclo negativo),");
        System.out.println("    resultando em complexidade de tempo O(|V| · |E|).");
    }

    private static void executarParteVII(String origemEscolhida) {
        System.out.println("\n====================================================================");
        System.out.println("PARTE VII — DESAFIO (OPCIONAL): ORIGEM LIVRE E OUTRA ORDEM DE ARESTAS");
        System.out.println("====================================================================");

        Grafo grafo = criarGrafoBase();
        List<Aresta> ordemOriginal = new ArrayList<>(grafo.getArestas());
        List<Aresta> ordemInvertida = new ArrayList<>(ordemOriginal);
        Collections.reverse(ordemInvertida);

        Vertice vOrigem = grafo.getVerticePorRotulo(origemEscolhida);
        if (vOrigem == null) {
            System.out.println("Origem '" + origemEscolhida + "' não encontrada; utilizando 'A'.");
            vOrigem = grafo.getVerticePorRotulo("A");
        }

        // Comparação na origem escolhida (padrão A) entre ordem original e ordem invertida, com e sem parada antecipada
        Grafo.ResultadoBellmanFord origComParada = grafo.bellmanFord(vOrigem, ordemOriginal, true, false);
        Grafo.ResultadoBellmanFord origSemParada = grafo.bellmanFord(vOrigem, ordemOriginal, false, false);
        Grafo.ResultadoBellmanFord invComParada = grafo.bellmanFord(vOrigem, ordemInvertida, true, false);
        Grafo.ResultadoBellmanFord invSemParada = grafo.bellmanFord(vOrigem, ordemInvertida, false, false);

        System.out.println("[1] Origem selecionada: " + vOrigem);
        System.out.println("  Ordem original  (com parada antecipada): "
                + origComParada.passadasExecutadas + " passadas -> "
                + grafo.formatarDistancias(origComParada.distancias));
        System.out.println("  Ordem original  (sem parada antecipada): "
                + origSemParada.passadasExecutadas + " passadas -> "
                + grafo.formatarDistancias(origSemParada.distancias));
        System.out.println("  Ordem invertida (com parada antecipada): "
                + invComParada.passadasExecutadas + " passadas -> "
                + grafo.formatarDistancias(invComParada.distancias));
        System.out.println("  Ordem invertida (sem parada antecipada): "
                + invSemParada.passadasExecutadas + " passadas -> "
                + grafo.formatarDistancias(invSemParada.distancias));

        System.out.println("\n  Rastreamento passo a passo com ordem invertida (origem " + vOrigem + "):");
        grafo.bellmanFord(vOrigem, ordemInvertida, true, true);

        // Demonstração com outra origem (C)
        System.out.println("\n[2] Execução a partir de outra origem ('C'):");
        Grafo.ResultadoBellmanFord resC = grafo.bellmanFord("C", true, false);
        System.out.println("  Distâncias a partir de C (passadas = " + resC.passadasExecutadas + "): "
                + grafo.formatarDistancias(resC.distancias));
        System.out.println("  Rota C -> F: " + formatarRota(resC.reconstruirCaminho(grafo.getVerticePorRotulo("F")))
                + " | Custo: " + formatarCusto(resC.distancias.get(grafo.getVerticePorRotulo("F"))));

        System.out.println("\nExplicação (Parte VII):");
        System.out.println("  A ordem das arestas altera os estados intermediários porque melhorias");
        System.out.println("  descobertas antes na mesma passada propagam-se imediatamente às arestas");
        System.out.println("  seguintes (na ordem original converge em 1 passada e para na 2ª; na ordem");
        System.out.println("  invertida exige 5 passadas). Contudo, na ausência de ciclos negativos");
        System.out.println("  alcançáveis, os menores custos finais são únicos e independentes da ordem,");
        System.out.println("  pois após até |V|-1 passadas todo caminho simples de até |V|-1 arestas");
        System.out.println("  terá sido obrigatoriamente relaxado na sequência.");
    }

    public static void main(String[] args) {
        String origemDesafio = (args != null && args.length > 0) ? args[0].trim().toUpperCase() : "A";

        executarParteI();
        Grafo grafoBase = criarGrafoBase();
        Grafo.ResultadoBellmanFord resultadoBase = executarParteII(grafoBase);
        executarParteIII(grafoBase);
        executarParteIV(grafoBase, resultadoBase);
        executarParteVEVi();
        executarParteVII(origemDesafio);
    }
}
