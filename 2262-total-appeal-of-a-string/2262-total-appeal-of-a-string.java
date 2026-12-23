import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long currAppeal = 0;
        long totalAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            currAppeal += i - lastSeen[idx];
            totalAppeal += currAppeal;
            lastSeen[idx] = i;
        }

        return totalAppeal;
    }
}