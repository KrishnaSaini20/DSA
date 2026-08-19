class Solution {
    public int maxSubarraySumCircular(int[] arr) {
        int curmax=0;
		int curmin=0;
		int total=0;
		int min=Integer.MAX_VALUE;
		int max=Integer.MIN_VALUE;
		for(int i =0;i<arr.length;i++){
		    curmax = Math.max(curmax+arr[i],arr[i]);
		    max = Math.max(max,curmax);
		    curmin = Math.min(curmin+arr[i],arr[i]);
		    min = Math.min(min,curmin);
		    total+=arr[i];
		}
		if(max<0){
		    return max;
		}
		else{
		    return Math.max(max,total-min);
		}
    }
}