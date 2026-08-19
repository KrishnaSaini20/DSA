class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
		ArrayList<Integer> ans = new ArrayList<>();
        int n = nums.length;
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer,Boolean> map = new HashMap();
        for(int num:nums){
            map.put(num,true);
        }
        for(int i =1;i<=n;i++){
            if(!map.containsKey(i)){
                list.add(i);

            }
        }
        return list;
    }
}