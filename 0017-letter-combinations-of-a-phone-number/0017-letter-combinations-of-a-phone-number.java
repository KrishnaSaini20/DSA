import java.util.*;

class Solution {
    public List<String> letterCombinations(String digits) {
        if (digits == null || digits.isEmpty()) return new ArrayList<>();
        return pad("", digits);
    }

    private List<String> pad(String prefix, String remaining) {
        if (remaining.isEmpty()) {
            List<String> list = new ArrayList<>();
            list.add(prefix);
            return list;
        }

        int digit = remaining.charAt(0) - '0';
        int st, len;

        if (digit >= 2 && digit <= 6) {
            st = (digit - 2) * 3;   
            
            len = 3;
        } else if (digit == 7) {
            st = 15;                
            len = 4;
        } else if (digit == 8) {
            st = 19;                
            len = 3;
        } else {
            st = 22;              
            len = 4;
        }

        List<String> result = new ArrayList<>();
        for (int i = 0; i < len; i++) {
            char c = (char) ('a' + st + i);
            result.addAll(pad(prefix + c, remaining.substring(1)));
        }
        return result;
    }
}