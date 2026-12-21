class Solution {
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        
        memo = new Boolean[m + 1][n + 1][2000];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int m = s1.length();
        int n = s2.length();

    
        if (i == m && j == n) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean res = false;

       
        if (i < m && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < m && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    res = true;
                    break;
                }
            }
        }
       
        else if (j < n && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < n && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    res = true;
                    break;
                }
            }
        }
     
        else if (diff > 0) {
            if (j < n) {
                res = dfs(s1, s2, i, j + 1, diff - 1);
            }
        }
       
        else if (diff < 0) {
            if (i < m) {
                res = dfs(s1, s2, i + 1, j, diff + 1);
            }
        }

        else {
            if (i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
                res = dfs(s1, s2, i + 1, j + 1, 0);
            }
        }

        memo[i][j][diff + 1000] = res;
        return res;
    }
}