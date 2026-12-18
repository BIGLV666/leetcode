package findAndReplacePattern;

import java.util.*;

class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        
        List<String> res = new ArrayList<>();
        for (String s : words) {
            boolean is = false;
            HashMap<Character, Character> pTos = new HashMap<>();
            HashMap<Character,Character>sToP=new HashMap<>();
            for (int i = 0; i < pattern.length(); i++) {
                if (pTos.getOrDefault(pattern.charAt(i), s.charAt(i)) != s.charAt(i)||sToP.getOrDefault(s.charAt(i),pattern.charAt(i))!=pattern.charAt(i)) {
                    
                    is = !is;
                    break;
                }

                pTos.put(pattern.charAt(i), s.charAt(i));
                sToP.put(s.charAt(i), pattern.charAt(i));
                
            }
            if (!is)
                res.add(s);
        }
        return res;
    }
}
