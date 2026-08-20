class Solution {
    public List<List<String>> groupAnagrams(String[] arr) {
      int n = arr.length;
	    HashMap<String,Boolean> map = new HashMap<>();
	    for(String num:arr){
	        map.put(num,false);
	    }
	    //{eat=false, tea=false, tan=false, ate=false, nat=false, bat=false}

	    List<List<String>> list = new ArrayList<>();
	    for(int i =0;i<n;i++){
	        if(map.get(arr[i])) continue;
	        List<String> group = new ArrayList<>();
	        group.add(arr[i]);
	        map.put(arr[i],true);
	        for(int j=i+1;j<n;j++){
	            if(isAnagram(arr[i],arr[j])){
	                group.add(arr[j]);
	                map.put(arr[j],true);
	            }
	        }
	        list.add(group);
	    }
	    return list;  
    }
    private static boolean isAnagram(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }
}