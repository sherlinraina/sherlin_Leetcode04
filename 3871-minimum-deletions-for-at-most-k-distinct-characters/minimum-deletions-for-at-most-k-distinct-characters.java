import java.util.*;
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        int[] counts = new int[26];
        int distinct = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                counts[distinct] = freq[i];
                distinct++;
            }
        }
        Arrays.sort(counts, 0, distinct);
        int deletions = 0;
        int remove = distinct - k;
        for (int i = 0; i < remove; i++) {
            deletions += counts[i];
        }
        return deletions;
    }
}