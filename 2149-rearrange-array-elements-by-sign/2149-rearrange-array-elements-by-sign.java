class Solution {
    public int[] rearrangeArray(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        int n = nums.length;
        ArrayList<Integer> list2 = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(nums[i]<0){
                list.add(nums[i]);
            }
            else{
                list2.add(nums[i]);
            }
        }
        int[] ans = new int[n];
         int posIndex = 0, negIndex = 0;
        for(int i=0;i<n;i++){
            if(i%2==0 && posIndex < list2.size()){
                ans[i] = list2.get(posIndex++);
            }
           else if (negIndex < list.size()) {
                ans[i] = list.get(negIndex++);
            }
        }
        return ans;
    }
}