package isAlienSorted;
import java.util.*;
class Solution {
    private Map<Character,Integer>table;
    public boolean isAlienSorted(String[] words, String order) {
        this.table=new HashMap<>();        
        for(int i=0;i<order.length();i++)table.put(order.charAt(i), i);
        List<String>res=new ArrayList<>();
        for(String s:words)res.add(s);
        res.sort((a,b)->compare(a, b));
        for(int i=0;i<res.size();i++)if(!res.get(i).equals(words[i]))return false;
        return true;
        

    }

    private int compare(String s1,String s2){
        int order1=0;
        int order2=0;
        for(int i=0;i<Math.min(s1.length(),s2.length());i++){
            order1+=table.get(s1.charAt(i));
            order2+=table.get(s2.charAt(i));
            if(order1!=order2)return order1-order2;
        }
        return s1.length()-s2.length();
    }
}