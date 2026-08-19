class Solution {
    public int maxArea(int[] arr) {

        
        int l = 0, r = arr.length - 1;
        int max = 0;

        while (l < r) {
            int area = Math.min(arr[l], arr[r]) * (r - l);
            max = Math.max(max, area);

            // Move the pointer with smaller height
            if (arr[l] < arr[r]) {
                l++;
            } else {
                r--;
            }
        }

        return max; // Expected: 49
    }
}
