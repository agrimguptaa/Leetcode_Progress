class Solution {
    int[] parent;
    int[] rank;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) {
            return;
        }
        if (rank[rootA] < rank[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }
        parent[rootB] = rootA;
        rank[rootA] += rank[rootB];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
        boolean[] result = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int rootU = find(requests[i][0]);
            int rootV = find(requests[i][1]);
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }
            boolean canMerge = true;
            for (int[] restriction : restrictions) {
                int x = find(restriction[0]);
                int y = find(restriction[1]);
                if ((x == rootU && y == rootV) || (x == rootV && y == rootU)) {
                    canMerge = false;
                    break;
                }
            }
            if (canMerge) {
                union(rootU, rootV);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }
        return result;
    }
}
