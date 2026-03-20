import java.util.Hashtable;

class Solution {
    public boolean isAnagram(String s, String t) {
        // Hashtable<Character, Integer> ht= new Hashtable<>();
        int n = s.length();
        int m = t.length();
        if(n!=m) return false;
        // for(int i=0;i<n;i++){
        //     char c = s.charAt(i);
        //     if(ht.containsKey(c)){
        //         ht.put(c, ht.get(c)+1);
        //     }
        //     else{
        //         ht.put(c, 1);
        //     }
        // }

        // for(int i=0;i<m;i++){
        //     char c = t.charAt(i);
        //     if(ht.containsKey(c) && ht.get(c)>0){
        //         ht.put(c, ht.get(c)-1);
        //     }
        //     else{
        //         return false;
        //     }
            
        // }

        // return true;

        int[] arr1 = new int[26];

        for(char c: s.toCharArray()){
            arr1[c-'a']++;
        }

        for(char c: t.toCharArray()){
            arr1[c-'a']--;
        }

        for(int a:arr1){
            if(a!=0){
                return false;
            }
        }

        return true;
    }
}