package org.dsa;

import java.util.List;

public class GraphDFS {
    public void dfs(List<List<Integer>> graph,
                    int cur, boolean[] visited) {

        visited[cur] = true;

        System.out.println(cur);

        for (int neighbour : graph.get(cur)) {

            if (!visited[neighbour]) {

                dfs(graph, neighbour, visited);
            }
        }
    }

}
