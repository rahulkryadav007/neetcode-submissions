class Solution {

    public boolean validTree(int n, int[][] edges) {

        if (edges.length != n - 1) {
            return false;
        }

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[n];

        // Start DFS
        if (!dfs(0, -1, adj, visited)) {
            return false;
        }

        // Check connectivity AFTER DFS
        for (boolean v : visited) {
            if (!v) {
                return false;
            }
        }

        return true;
    }

    private boolean dfs(int node, int parent,
                        List<List<Integer>> adj,
                        boolean[] visited) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {

            if (neighbor == parent) {
                continue;
            }

            if (visited[neighbor]) {
                return false;
            }

            if (!dfs(neighbor, node, adj, visited)) {
                return false;
            }
        }

        return true;
    }
}