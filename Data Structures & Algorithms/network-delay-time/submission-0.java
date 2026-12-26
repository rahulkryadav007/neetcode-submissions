
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        // 1. Create adjacency list
        List<int[]>[] adj = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            adj[u].add(new int[]{v, w});
        }

        // 2. Initialize distances
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[k] = 0;

        // 3. Min Heap
        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        pq.offer(new int[]{k, 0});

        // 4. Dijkstra
        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int node = curr[0];
            int time = curr[1];

            // Skip outdated entries
            if (time > dist[node]) {
                continue;
            }

            for (int[] neighbor : adj[node]) {

                int nextNode = neighbor[0];
                int weight = neighbor[1];

                int newTime = time + weight;

                if (newTime < dist[nextNode]) {

                    dist[nextNode] = newTime;

                    pq.offer(new int[]{nextNode, newTime});
                }
            }
        }

        // 5. Find maximum shortest distance
        int ans = 0;

        for (int i = 1; i <= n; i++) {

            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }

            ans = Math.max(ans, dist[i]);
        }

        return ans;
    }
}
