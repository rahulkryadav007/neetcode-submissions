
class Solution {
    public int minCostConnectPoints(int[][] points) {

        int n = points.length;

        int[] minDist = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(minDist, Integer.MAX_VALUE);

        minDist[0] = 0;

        int totalCost = 0;

        for (int i = 0; i < n; i++) {

            int minIndex = -1;

            // Find minimum distance unvisited point
            for (int j = 0; j < n; j++) {
                if (!visited[j] &&
                    (minIndex == -1 || minDist[j] < minDist[minIndex])) {

                    minIndex = j;
                }
            }

            // Connect this point
            visited[minIndex] = true;
            totalCost += minDist[minIndex];

            // Update distances of remaining points
            for (int j = 0; j < n; j++) {

                if (!visited[j]) {

                    int distance =
                        Math.abs(points[minIndex][0] - points[j][0])
                        + Math.abs(points[minIndex][1] - points[j][1]);

                    minDist[j] = Math.min(minDist[j], distance);
                }
            }
        }

        return totalCost;
    }
}
