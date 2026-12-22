class Solution {
    public int missingNumber(int[] nums) {

        Arrays.sort(nums);
       int start=0;
       
        int missing=0;
       while(start<nums.length){
        if(nums[start]==start){
            start++;
            
        }else{
            return start;
        }
       }
       return start;
    }
}