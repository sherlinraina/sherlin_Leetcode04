import java.util.HashMap;
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i=0; i<nums.length; i++){
            map.put(nums[i],i);
        }
        for (int i=0; i<operations.length; i++){
            int oldNum = operations[i][0];
            int newNum = operations[i][1];
            int index = map.get(oldNum);
            nums[index] = newNum;
            map.remove(oldNum);
            map.put(newNum, index);
        }
        return nums;
    }
}