class Solution {
    public int longestIncreasingPath(int[][] matrix) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        int[][] indegree = new int[rows][cols];

        int[][] directions = {
            {0, 1},
            {0, -1},
            {1, 0},
            {-1, 0}
        };

        Queue<int[]> queue = new LinkedList<>();

        // Calculate indegree of every cell
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                for (int[] d : directions) {
                    int nr = r + d[0];
                    int nc = c + d[1];

                    if (nr >= 0 && nr < rows &&
                        nc >= 0 && nc < cols &&
                        matrix[nr][nc] < matrix[r][c]) {

                        indegree[r][c]++;
                    }
                }

                // Cells with indegree 0
                if (indegree[r][c] == 0) {
                    queue.offer(new int[]{r, c});
                }
            }
        }

        int pathLength = 0;

        // BFS level by level
        while (!queue.isEmpty()) {

            int size = queue.size();
            pathLength++;

            for (int i = 0; i < size; i++) {

                int[] cell = queue.poll();

                int r = cell[0];
                int c = cell[1];

                for (int[] d : directions) {

                    int nr = r + d[0];
                    int nc = c + d[1];

                    if (nr >= 0 && nr < rows &&
                        nc >= 0 && nc < cols &&
                        matrix[nr][nc] > matrix[r][c]) {

                        indegree[nr][nc]--;

                        if (indegree[nr][nc] == 0) {
                            queue.offer(new int[]{nr, nc});
                        }
                    }
                }
            }
        }

        return pathLength;
    }
}
