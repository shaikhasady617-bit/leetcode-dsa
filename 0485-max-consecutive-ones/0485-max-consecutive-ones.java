
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int a = 0;
        int index = 0;

        int[] n = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                a++;
            } else {
                n[index] = a;
                a = 0;
                index++;
            }
        }

        if (index < n.length) {
             n[index] = a;
                }

        return Arrays.stream(n).max().getAsInt();
    }
}
