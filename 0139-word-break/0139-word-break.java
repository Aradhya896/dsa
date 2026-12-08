
class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>(wordDict);
        Boolean[] dp = new Boolean[s.length()];

        return func(0, s, set, dp);
    }

    boolean func(int i, String s, Set<String> set, Boolean[] dp) {

        if (i == s.length()) {
            return true;
        }

        if (dp[i] != null) {
            return dp[i];
        }

        for (int j = i + 1; j <= s.length(); j++) {

            String word = s.substring(i, j);

            if (set.contains(word)) {
                if (func(j, s, set, dp)) {
                    return dp[i] = true;
                }
            }
        }

        return dp[i] = false;
    }
}

