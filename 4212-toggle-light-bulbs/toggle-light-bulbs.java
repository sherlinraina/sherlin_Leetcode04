import java.util.*;
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] status = new boolean[101];
        for (int bulb : bulbs) {
            status[bulb] = !status[bulb];
        }
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (status[i]) {
                result.add(i);
            }
        }
        return result;
    }
}