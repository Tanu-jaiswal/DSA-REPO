class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        
        // Count frequency of each lowercase English letter
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        
        // Sort frequencies in ascending order
        Arrays.sort(freq);
        
        // Sum the smallest frequencies until at most k distinct characters remain
        // Since freq has 26 elements, the largest k frequencies are at indices (26 - k) to 25
        int deletions = 0;
        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i];
        }
        
        return deletions;
    }
}