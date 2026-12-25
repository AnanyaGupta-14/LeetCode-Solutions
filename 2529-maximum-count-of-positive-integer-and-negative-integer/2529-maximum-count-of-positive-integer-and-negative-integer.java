class Solution {
    public int maximumCount(int[] nums) {
        int lo = 0;
        int hi = nums.length;

        while(lo<hi){
            int mid = (lo+hi)/2;
            if(nums[mid]<0) lo = mid+1;
            else{
                hi = mid;
            }
        }
        int neg = lo;

        lo = 0;
        hi = nums.length;

        while(lo<hi){
            int mid = (lo+hi)/2;
            if(nums[mid]<=0) lo = mid+1;
            else hi = mid;
        }

        int pos = nums.length - lo;

        return Math.max(pos, neg);
    }
}