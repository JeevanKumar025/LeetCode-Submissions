class Solution {
    public int distinctEchoSubstrings(String text) {
        int n = text.length();

        int[][] lcp = new int[n + 1][n + 1];

        HashSet<String> set = new HashSet<>();
        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j > i; j--) {
                if (text.charAt(i) == text.charAt(j)) {
                    lcp[i][j] = 1 + lcp[i + 1][j + 1];
                }
            }
        }

        for (int len = 1; len <= n / 2; len++) {
            for (int i = 0; i + 2 * len <= n; i++) {

                if (lcp[i][i + len] >= len) {
                    String sub = text.substring(i, i + 2 * len);
                    set.add(sub);
                }
            }
        }

        return set.size();
    }
}
