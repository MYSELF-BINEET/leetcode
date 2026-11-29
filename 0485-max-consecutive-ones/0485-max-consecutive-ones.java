class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxCnt=0,cnt=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                cnt++;
            }else{
                cnt=0;
            }

            maxCnt=Math.max(cnt,maxCnt);
        }

        return maxCnt;
    }
}