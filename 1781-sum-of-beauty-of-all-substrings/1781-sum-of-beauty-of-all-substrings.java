class Solution {
    public int beautySum(String s) {
       int n = s.length();
        int total = 0;

        
        for (int i = 0; i < n; i++) {
            HashMap<Character, Integer> freq = new HashMap<>();
            for (int j = i; j < n; j++) {
                char ch = s.charAt(j);
                freq.put(ch, freq.getOrDefault(ch, 0) + 1);

               
                int max = Integer.MIN_VALUE;
                int min = Integer.MAX_VALUE;

                for (int val : freq.values()) {
                    max = Math.max(max, val);
                    min = Math.min(min, val);
                }

                total += (max - min);
            }
        }

        return total;
    }
}