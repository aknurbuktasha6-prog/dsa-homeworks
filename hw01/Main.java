import java.util.*;

public class Main {
    static int[] p;

    public static void Kruskal(String[] args) {
        int V = 4; // Төбелер саны (0, 1, 2, 3)
        int[][] edges = {
            {0, 1, 10}, {0, 2, 6}, {0, 3, 5}, {1, 3, 15}, {2, 3, 4}
        };

        p = new int[V];
        for (int i = 0; i < V; i++) p[i] = i;

        Arrays.sort(edges, (a, b) -> a[2] - b[2]);
        int cost = 0;

        System.out.println("Таңдалған қабырғалар (Kruskal):");
        for (int[] e : edges) {
            int u = find(e[0]), v = find(e[1]);
            if (u != v) {
                p[u] = v;
                cost += e[2];
                System.out.println(e[0] + " - " + e[1] + " : " + e[2]);
            }
        }
        System.out.println("Минималды жалпы салмақ: " + cost);
    }

    static int find(int x) {
        return p[x] == x ? x : (p[x] = find(p[x]));
    }
}