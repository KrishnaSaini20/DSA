class Solution {
    public int numberOfSteps(int num) {
        return helper(num,0);
    }
    private int helper(int n, int s){
        if(n==0){
            return s;
        }
        int rem = n%10;
        if(rem%2==0){
            return helper(n/2,s+1);
        }
        return helper(n-1,s+1);
    }
}