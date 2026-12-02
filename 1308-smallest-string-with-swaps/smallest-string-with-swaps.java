class Solution {
    int[] parent;
    int find(int x){
        if (parent[x]!=x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    void union (int a,int b){
        int x = find(a);
        int y = find(b);
        if (x!=y){
            parent[x] = y;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i=0;i<n;i++) {
            parent[i] = i;
        }
        for (List<Integer> pair : pairs){
            union(pair.get(0),pair.get(1));
        }

        List<List<Character>> groups = new ArrayList<>();
        for (int i=0;i<n;i++) {
            groups.add(new ArrayList<>());
        }
        for (int i=0;i<n;i++) {
            groups.get(find(i)).add(s.charAt(i));
        }
        for (int i=0;i<n;i++){
            Collections.sort(groups.get(i));
        }

        StringBuilder sb = new StringBuilder();
        int[] index = new int[n];
        for (int i=0;i<n;i++){
            int root = find(i);
            sb.append(groups.get(root).get(index[root]));
            index[root]++;
        }
        return sb.toString();
    }
}