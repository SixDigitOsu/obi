import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class grafo {
    static ArrayList<Integer>[] adj;
    static boolean[] visitado;
    static ArrayList<Character> componente;

    static void dfs(int atual) {
        visitado[atual] = true;
        componente.add((char) ('a' + atual));

        for (int vizinho : adj[atual]) {
            if (!visitado[vizinho]) {
                dfs(vizinho);
            }
        }
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int testes = entrada.nextInt();

        for (int casoAtual = 1; casoAtual <= testes; casoAtual++) {
            int vertices = entrada.nextInt();
            int arestas = entrada.nextInt();

            adj = new ArrayList[vertices];
            visitado = new boolean[vertices];

            for (int i = 0; i < vertices; i++) {
                adj[i] = new ArrayList<>();
            }

            for (int i = 0; i < arestas; i++) {
                char a = entrada.next().charAt(0);
                char b = entrada.next().charAt(0);

                int u = a - 'a';
                int v = b - 'a';

                adj[u].add(v);
                adj[v].add(u);
            }

            int quantidadeComponentes = 0;
            System.out.println("Case #" + casoAtual + ":");

            for (int i = 0; i < vertices; i++) {
                if (!visitado[i]) {
                    componente = new ArrayList<>();
                    dfs(i);
                    Collections.sort(componente);

                    for (char letra : componente) {
                        System.out.print(letra + ",");
                    }
                    System.out.println();

                    quantidadeComponentes++;
                }
            }

            System.out.println(quantidadeComponentes + " connected components");
            System.out.println();
        }

        entrada.close();
    }
}