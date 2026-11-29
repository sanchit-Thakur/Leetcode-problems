class Solution {
    private static class DSU {
        int[] parent;
        int[] size;

        DSU(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) return;

            if (size[rootA] < size[rootB]) {
                int temp = rootA;
                rootA = rootB;
                rootB = temp;
            }
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);
        boolean[] ans = new boolean[requests.length];

        for (int j = 0; j < requests.length; j++) {
            int u = requests[j][0];
            int v = requests[j][1];

            int rootU = dsu.find(u);
            int rootV = dsu.find(v);

            if (rootU == rootV) {
                ans[j] = true;
                continue;
            }

            boolean canMerge = true;
            for (int[] res : restrictions) {
                int rx = dsu.find(res[0]);
                int ry = dsu.find(res[1]);

                if ((rx == rootU && ry == rootV) || (rx == rootV && ry == rootU)) {
                    canMerge = false;
                    break;
                }
            }

            if (canMerge) {
                dsu.union(rootU, rootV);
                ans[j] = true;
            } else {
                ans[j] = false;
            }
        }

        return ans;
    }
}