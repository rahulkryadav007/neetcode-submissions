class Solution {
    public int swimInWater(int[][] grid) {

        int n = grid.length;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        boolean[][] visited = new boolean[n][n];

        // {elevation, row, column}
        pq.offer(new int[]{grid[0][0], 0, 0});

        int[][] directions = {
            {0, 1},  // Right
            {0, -1}, // Left
            {1, 0},  // Down
            {-1, 0}  // Up
        };

        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int elevation = current[0];
            int row = current[1];
            int col = current[2];

            if (visited[row][col]) {
                continue;
            }

            visited[row][col] = true;

            // Destination reached
            if (row == n - 1 && col == n - 1) {
                return elevation;
            }

            // Explore four directions
            for (int[] dir : directions) {

                int newRow = row + dir[0];
                int newCol = col + dir[1];

                if (newRow >= 0 && newRow < n &&
                    newCol >= 0 && newCol < n &&
                    !visited[newRow][newCol]) {

                    int newElevation = Math.max(
                        elevation,
                        grid[newRow][newCol]
                    );

                    pq.offer(new int[]{
                        newElevation, newRow, newCol
                    });
                }
            }
        }

        return -1;
    }
}
