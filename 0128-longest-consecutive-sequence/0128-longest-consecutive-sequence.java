class Solution {
    public int longestConsecutive(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer> map = new HashSet<>();
        for(int num:nums){
            map.add(num);
        }
        int longest =0;
        for(int num:map){
            if(!map.contains(num-1)){
                    int current =num;
                    int length =1;
                    while(map.contains(current+1)){
                        current++;
                        length++;
                    }
                    longest = Math.max(longest,length);
            }
        }
        return longest;
       
    }
}