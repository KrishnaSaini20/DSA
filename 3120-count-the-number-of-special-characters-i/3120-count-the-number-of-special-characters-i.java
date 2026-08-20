class Solution {
    public int numberOfSpecialChars(String word) {
      int n = word.length();
        int count = 0;
        String visited = "";  // to avoid double counting

        for (int i = 0; i < n; i++) {
            char ch = word.charAt(i);

            // Only check lowercase to avoid double-counting
            if (Character.isLowerCase(ch)) {
                char upper = Character.toUpperCase(ch);

                // brute force search: check if uppercase exists
                for (int j = 0; j < n; j++) {
                    if (word.charAt(j) == upper && visited.indexOf(ch) == -1) {
                        count++;
                        visited += ch; // mark as counted
                        break;
                    }
                }
            }
        }
        return count;
    }
}