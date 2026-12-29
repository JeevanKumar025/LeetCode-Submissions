import java.util.*;

class Solution {
    public String longestDupSubstring(String s) {
        int n = s.length();
        int left = 1, right = n - 1;
        int start = -1, maxLen = 0;

        long mod = (1L << 31) - 1;
        long base = 26;

        while (left <= right) {
            int len = left + (right - left) / 2;
            int index = findDuplicate(s, len, base, mod);
            if (index != -1) {
                start = index;
                maxLen = len;
                left = len + 1;
            } else {
                right = len - 1;
            }
        }
        return start == -1 ? "" : s.substring(start, start + maxLen);
    }

    private int findDuplicate(String s, int len, long base, long mod) {
        int n = s.length();
        long hash = 0;
        long power = 1;
        for (int i = 0; i < len; i++) {
            hash = (hash * base + (s.charAt(i) - 'a')) % mod;
            power = (power * base) % mod;
        }
        HashMap<Long, List<Integer>> map = new HashMap<>();
        map.computeIfAbsent(hash, k -> new ArrayList<>()).add(0);
        for (int i = len; i < n; i++) {
            hash = (hash * base - (s.charAt(i - len) - 'a') * power
                    + (s.charAt(i) - 'a')) % mod;
            if (hash < 0) hash += mod;
            int start = i - len + 1;
            if (map.containsKey(hash)) {
                for (int prev : map.get(hash)) {
                    if (s.regionMatches(prev, s, start, len)) {
                        return start;
                    }
                }
            }
            map.computeIfAbsent(hash, k -> new ArrayList<>()).add(start);
        }
        return -1;
    }
}