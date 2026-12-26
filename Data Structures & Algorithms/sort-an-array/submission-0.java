class Solution {
    public int[] sortArray(int[] nums) {
        int low = 0;
        int high = nums.length-1;      
        quickSort(nums, low, high);
        return nums;
    }

    public void quickSort(int[] nums, int low, int high){
        if(low < high){
            int partitionIndex = getPartitionIndex(nums, low, high); 
            quickSort(nums, low, partitionIndex-1);
            quickSort(nums, partitionIndex+1, high);
        }
    }

    private int getPartitionIndex(int[] nums, int low, int high){
        int pivotIndex = low;
        int start = low;
        int end = high;
        while(start < end){
            while(start < high && nums[start] <= nums[pivotIndex]){
                start++;
            }
            while( end > low && nums[end] > nums[pivotIndex]){
                end--;
            }
            if(start < end){
                int temp = nums[end];
                nums[end] = nums[start];
                nums[start] = temp;                
            }
        }
        int temp = nums[end];
        nums[end] = nums[pivotIndex];
        nums[pivotIndex] = temp;        
        return end;
    }   
}