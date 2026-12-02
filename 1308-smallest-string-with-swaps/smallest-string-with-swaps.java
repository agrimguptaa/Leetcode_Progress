class Solution {
    private int[][] aux;
    private int[] parent;
    private int[] rank;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        aux = new int[n][];
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }
        char[] str = s.toCharArray();
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }
        for (int i = 0; i < n; i++) {
            int root = root(i);
            if (aux[root] == null) {
                aux[root] = new int[26];
            }
            aux[root][str[i] - 'a']++;
        }
        for (int i = 0; i < n; i++) {
            int root = root(i);
            int index = 0;
            while (aux[root][index] == 0) {
                index++;
            }
            aux[root][index]--;
            str[i] = (char) (index + 'a');
        }
        return new String(str);
    }

    private boolean connected(int p, int q) {
        return root(p) == root(q);
    }

    private int root(int node) {
        while (node != parent[node]) {
            parent[node] = parent[parent[node]];
            node = parent[node];
        }
        return node;
    }

    private void union(int p, int q) {
        int rootP = root(p);
        int rootQ = root(q);
        if (rootP != rootQ) {
            if (rank[rootP] > rank[rootQ]) {
                parent[rootP] = rootQ;
            } else if (rank[rootP] < rank[rootQ]) {
                parent[rootQ] = rootP;
            } else {
                parent[rootP] = rootQ;
                rank[rootQ]++;
            }
        }
    }
}