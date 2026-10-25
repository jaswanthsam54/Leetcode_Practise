import java.util.*;
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int[] s_arr=new int[26]; // Array Storing Chars in s
        int[] p_arr=new int[26]; // Array Storing Chars in p
        List<Integer> result=new ArrayList<>();
        for(char c:p.toCharArray()){ // Adding p chars in p_arr
            p_arr[c-'a']++;
        }
        for(int i=0;i<s.length();i++){ // Sliding Window 
            char ch=s.charAt(i);
            s_arr[ch-'a']++; //Add the ith window
            if(i>=p.length()){ // if limit exceedes remove the left ele
                s_arr[s.charAt(i-p.length())-'a']--;
            }
            if(Arrays.equals(s_arr,p_arr)){ // if equals return the start index
                result.add(i-p.length()+1);
            }
        }
        return result;
    }
}