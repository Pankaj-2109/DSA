
class Solution {
    Map<Integer, Deque<Integer>> adj = new HashMap<>();
    List<int[]> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        // Step 1: Build graph and calculate degrees
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Step 2: Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Step 3: Apply Hierholzer's Algorithm
        dfs(start);

        // Step 4: Reverse the result
        Collections.reverse(result);

        // Step 5: Convert list to 2D array
        int[][] ans = new int[result.size()][2];

        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }

    private void dfs(int node) {

        Deque<Integer> neighbors = adj.get(node);

        while (neighbors != null && !neighbors.isEmpty()) {

            int next = neighbors.pollFirst();

            dfs(next);

            result.add(new int[]{node, next});
        }
    }
}
