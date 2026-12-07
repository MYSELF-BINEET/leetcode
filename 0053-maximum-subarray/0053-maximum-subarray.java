class Solution {
    public int maxSubArray(int[] nums) {
        int ms=Integer.MIN_VALUE;
        int cs=0;

        for(int val:nums){
            cs=cs+val;
            ms=Math.max(cs,ms);

            if(cs<0){
                cs=0;
            }
        }

        return ms;
    }
}