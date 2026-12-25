import java.util.*;
class Solution {
    public int flipLights(int n, int presses) {
        int m = Math.min(n, 6);
        Set<String> result = new HashSet<>();
        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);
            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }
            boolean[] bulbs = new boolean[m];
            Arrays.fill(bulbs, true);
            for (int i = 0; i < m; i++) {
                int label = i + 1;
                if ((mask & 1) != 0) {
                    bulbs[i] = !bulbs[i];
                }
                if ((mask & 2) != 0 && label % 2 == 0) {
                    bulbs[i] = !bulbs[i];
                }
                if ((mask & 4) != 0 && label % 2 == 1) {
                    bulbs[i] = !bulbs[i];
                }
                if ((mask & 8) != 0 && (label - 1) % 3 == 0) {
                    bulbs[i] = !bulbs[i];
                }
            }
            StringBuilder status = new StringBuilder();
            for (boolean bulb : bulbs) {
                status.append(bulb ? '1' : '0');
            }
            result.add(status.toString());
        }
        return result.size();
    }
}