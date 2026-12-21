class Solution {
    private Boolean[][][] memo;
    public boolean possiblyEquals(String s1, String s2) {
        memo = new Boolean[s1.length() + 1][s2.length() + 1][2000];
        return dfs(s1.toCharArray(), s2.toCharArray(), 0, 0, 0);
    }
    private boolean dfs(char[] s1, char[] s2, int i, int j, int diff) {
        if (i == s1.length && j == s2.length) {
            return diff == 0;
        }
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }
        boolean res = false;
        if (i < s1.length && Character.isDigit(s1[i])) {
            int val = 0;
            for (int k = i; k < s1.length && Character.isDigit(s1[k]); k++) {
                val = val * 10 + (s1[k] - '0');
                if (dfs(s1, s2, k + 1, j, diff + val)) {
                    res = true;
                    break;
                }
            }
        } else if (j < s2.length && Character.isDigit(s2[j])) {
            int val = 0;
            for (int k = j; k < s2.length && Character.isDigit(s2[k]); k++) {
                val = val * 10 + (s2[k] - '0');
                if (dfs(s1, s2, i, k + 1, diff - val)) {
                    res = true;
                    break;
                }
            }
        } else if (diff == 0) {
            if (i < s1.length && j < s2.length && s1[i] == s2[j]) {
                res = dfs(s1, s2, i + 1, j + 1, 0);
            }
        } else if (diff > 0) {
            if (j < s2.length) {
                res = dfs(s1, s2, i, j + 1, diff - 1);
            }
        } else {
            if (i < s1.length) {
                res = dfs(s1, s2, i + 1, j, diff + 1);
            }
        }
        return memo[i][j][diff + 1000] = res;
    }
}