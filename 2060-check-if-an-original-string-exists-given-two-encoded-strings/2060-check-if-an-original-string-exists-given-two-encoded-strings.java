import java.util.HashMap;
import java.util.Map;

class Solution {
    private String s1, s2;
    private Map<Long, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.memo = new HashMap<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        int m = s1.length();
        int n = s2.length();

        if (i == m && j == n) {
            return diff == 0;
        }

        long key = (((long) i * (n + 1) + j) * 4001L) + (diff + 2000);
        Boolean cached = memo.get(key);
        if (cached != null) {
            return cached;
        }

        boolean ans = false;

        // Expand digits in s1 (adds to s1's lead)
        if (i < m && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < m && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    ans = true;
                    break;
                }
            }
        }
        // Expand digits in s2 (adds to s2's lead -> decreases diff)
        else if (j < n && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    ans = true;
                    break;
                }
            }
        }
        // s1 is ahead -> consume a letter from s2
        else if (diff > 0) {
            if (j < n) {
                ans = dfs(i, j + 1, diff - 1);
            }
        }
        // s2 is ahead -> consume a letter from s1
        else if (diff < 0) {
            if (i < m) {
                ans = dfs(i + 1, j, diff + 1);
            }
        }
        // Aligned on letters -> both must match
        else {
            if (i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(i + 1, j + 1, 0);
            }
        }

        memo.put(key, ans);
        return ans;
    }
}