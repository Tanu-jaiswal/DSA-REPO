class Solution {
    public int countWords(String[] words1, String[] words2) {
        Map<String, Integer> count1 = new HashMap<>();
        Map<String, Integer> count2 = new HashMap<>();

        // Count word frequencies in words1
        for (String word : words1) {
            count1.put(word, count1.getOrDefault(word, 0) + 1);
        }

        // Count word frequencies in words2
        for (String word : words2) {
            count2.put(word, count2.getOrDefault(word, 0) + 1);
        }

        int result = 0;
        // Count words appearing exactly once in both maps
        for (String word : count1.keySet()) {
            if (count1.get(word) == 1 && count2.getOrDefault(word, 0) == 1) {
                result++;
            }
        }

        return result;
    }
}