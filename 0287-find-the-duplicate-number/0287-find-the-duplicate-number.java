class Solution {
    public int findDuplicate(int[] arr) {
        int n = arr.length;
        // int [] arr = new int[n];
        Arrays.sort(arr);
        for(int i=0;i<n;i++){
            if(arr[i] == arr[i+1]){
                return arr[i];
            }
        }
        return -1;
    }
}