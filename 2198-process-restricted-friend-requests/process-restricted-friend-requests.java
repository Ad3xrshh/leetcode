class Solution {
    int[] parent;
    int find(int x) {
        while (parent[x]!=x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean[] result = new boolean[requests.length];
        parent = new int[n];
        for (int i=0;i<n;i++) {
            parent[i] = i;
        }
        for (int j=0;j<requests.length;j++) {
            int pu = find(requests[j][0]);
            int pv = find(requests[j][1]);
            boolean ok = true;
            if (pu != pv) {
                for (int[] r : restrictions) {
                    int px = find(r[0]);
                    int py = find(r[1]);
                    if ((px == pu && py == pv) || (px == pv && py == pu)) {
                        ok = false;
                        break;
                    }
                }
            }
            if (ok) {
                parent[pu] = pv;
            }
            result[j] = ok;
        }
        return result;
    }
}