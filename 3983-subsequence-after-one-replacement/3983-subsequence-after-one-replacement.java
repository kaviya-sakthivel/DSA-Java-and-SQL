class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }
        
        // pref[i] = earliest index in t where s[0..i] finishes matching
        int[] pref = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                pref[i] = j;
                j++;
            } else {
                pref[i] = m; // Impossible to match
            }
        }
        
        // Already a valid subsequence with 0 replacements
        if (pref[n - 1] < m) {
            return true;
        }
        
        // suff[i] = latest index in t where s[i..n-1] starts matching
        int[] suff = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suff[i] = j;
                j--;
            } else {
                suff[i] = -1; // Impossible to match
            }
        }
        
        // Try replacing s[i] for every index i
        for (int i = 0; i < n; i++) {
            int leftBound = (i == 0) ? -1 : pref[i - 1];
            int rightBound = (i == n - 1) ? m : suff[i + 1];
            
            // Both prefix and suffix must be valid, with at least 1 index between them in t
            if (leftBound < m && rightBound > -1 && leftBound + 1 < rightBound) {
                return true;
            }
        }
        
        return false;
    }
}