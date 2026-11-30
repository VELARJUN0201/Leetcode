class Solution {
    public int shortestPathBinaryMatrix(int[][] g) {
        int n = g.length;
        if (g[0][0] != 0 || g[n - 1][n - 1] != 0)
            return -1;
        int[][] d = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 }, { 1, 1 }, { 1, -1 }, { -1, 1 }, { -1, -1 } };
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[] { 0, 0, 1 });
        g[0][0] = 1;
        while (!q.isEmpty()) {
            int[] x = q.poll();
            if (x[0] == n - 1 && x[1] == n - 1)
                return x[2];
            for (int[] z : d) {
                int r = x[0] + z[0], c = x[1] + z[1];
                if (r >= 0 && c >= 0 && r < n && c < n && g[r][c] == 0) {
                    g[r][c] = 1;
                    q.offer(new int[] { r, c, x[2] + 1 });
                }
            }
        }
        return -1;
    }
}