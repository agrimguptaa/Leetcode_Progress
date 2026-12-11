class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int[] pre = new int[n + 1];
        int[] suf = new int[n + 1];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == m) {
                break;
            }
            pre[i + 1] = ++j;
        }
        if (pre[n] != 0 || n == 0) {
            return true;
        }
        suf[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0) {
                suf[i] = -1;
            } else {
                suf[i] = j--;
            }
        }
        for (int i = 0; i < n; i++) {
            if (i > 0 && pre[i] == 0) {
                continue;
            }
            if (suf[i + 1] == -1) {
                continue;
            }
            int prefixEnd = (i == 0) ? 0 : pre[i];
            if (prefixEnd < suf[i + 1]) {
                return true;
            }
        }
        return false;
    }
}