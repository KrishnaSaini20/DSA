class Solution {
    public int splitArray(int[] nums, int k) {
        int low = 0, high = 0;
        for(int num : nums) {
            low = Math.max(low, num); // largest element
            high += num;              // total sum
        }
        
        while(low < high) {
            int mid = low + (high - low) / 2;
            if(canSplit(nums, k, mid)) {
                high = mid; // try smaller
            } else {
                low = mid + 1; // need larger
            }
        }
        return low;
    }
    
    private boolean canSplit(int[] nums, int k, int maxSum) {
        int count = 1, sum = 0;
        for(int num : nums) {
            if(sum + num > maxSum) {
                count++;
                sum = num;
                if(count > k) return false;
            } else {
                sum += num;
            }
        }
        return true;
    }
}
