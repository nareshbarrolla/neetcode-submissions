class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        if(nums1.length > nums2.length){
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length; 
        int n = nums2.length;
        int total = m+n;
        int leftPartitionSize = (total+1)/2;

        int low = 0;
        int high = m;

        while(low <= high){
            int p1 = low + (high-low)/2;
            int p2 = leftPartitionSize - p1;

            int l1 = p1 == 0 ? Integer.MIN_VALUE : nums1[p1-1];
            int r1 = p1 == m ? Integer.MAX_VALUE : nums1[p1];

            int l2 = p2 == 0 ? Integer.MIN_VALUE : nums2[p2-1];
            int r2 = p2 == n ? Integer.MAX_VALUE : nums2[p2];

            if(l1 <= r2 && l2 <= r1){
                int leftMax = Math.max(l1,l2);
                int rightmin = Math.min(r1,r2);                

                if(total%2 != 0){
                    return leftMax;
                }
                return (leftMax+rightmin)/2.0;
            } else if (l1 > r2){
                high = p1-1;
            } else{
                low = p1+1;
            }
        }
        return 0.0;
    }
}
