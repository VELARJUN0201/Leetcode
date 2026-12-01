class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start, int end) {
               List<double[]>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < edges.length; i++) {
            int a = edges[i][0];
            int b = edges[i][1];
            double probability = succProb[i];

            graph[a].add(new double[]{b, probability});
            graph[b].add(new double[]{a, probability});
        }

        double[] best = new double[n];
        best[start] = 1.0;

        PriorityQueue<double[]> pq =
                new PriorityQueue<>((a, b) -> Double.compare(b[1], a[1]));
        pq.offer(new double[]{start, 1.0});

        while (!pq.isEmpty()) {
            double[] current = pq.poll();
            int node = (int) current[0];
            double probability = current[1];

            if (probability < best[node]) {
                continue;
            }

            if (node == end) {
                return probability;
            }

            for (double[] edge : graph[node]) {
                int next = (int) edge[0];
                double newProbability = probability * edge[1];

                if (newProbability > best[next]) {
                    best[next] = newProbability;
                    pq.offer(new double[]{next, newProbability});
                }
            }
        }

        return 0.0;
    }
}