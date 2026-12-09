class Solution {
    public int removeDuplicates(int[] nums) {
        int i = 0;
        int j = 0;
        for(    ; i<nums.length; i++){
            boolean dup = false;
            while(j<nums.length && nums[i]==nums[j]) {
                j++;
                dup = true;
            }
            if(j>=nums.length) break;
            if(dup) nums[i+1] = nums[j];
        }
        return ++i;
    }
}