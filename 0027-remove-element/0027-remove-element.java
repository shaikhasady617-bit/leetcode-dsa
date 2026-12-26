class Solution {
    public int removeElement(int[] nums, int val) {

        int k=nums.length;
        for(int i=0;i<k;i++){

            if(nums[i]==val){
            int j=i;
            while(j<k-1){
                    nums[j]=nums[j+1];
                    j++;
            }

            k--;
            i--;
            }
        }
        return k;
    }
}