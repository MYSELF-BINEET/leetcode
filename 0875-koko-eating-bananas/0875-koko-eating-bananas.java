class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low=1;
        int high=Arrays.stream(piles).max().getAsInt();
        int result=0;

        while(low<=high){
            int mid=low+(high-low)/2;

            if(possible(piles,h,mid)){
                result=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }

        return result;
    }

    private boolean possible(int[] piles,int h,int mid){
        
        long hours = 0;
        for (int pile : piles) {
            hours += pile / mid;
            if (pile % mid != 0) hours++;
        }

        return hours<=h;
    }
}