class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        // HashMap<Character, Integer> hashmap = new HashMap<>();
        // int mag_len = magazine.length();
        // if(ransomNote.length()>mag_len){
        //     return false;
        // }

        // for(int i=0; i<mag_len; i++){
        //     Integer key = hashmap.get(magazine.charAt(i));
        //     if(key==null){
        //         hashmap.put(magazine.charAt(i), 1);
        //     }
        //     else{
        //         hashmap.put(magazine.charAt(i), key+1);
        //     }
        // }

        // for(int i=0; i<ransomNote.length();i++){
        //     Integer key = hashmap.get(ransomNote.charAt(i));
        //     if(key==null){
        //         return false;
        //     }
        //     else{
        //         if(key==1){
        //             hashmap.remove(ransomNote.charAt(i));
        //         }
        //         else{
        //             hashmap.put(ransomNote.charAt(i), key-1);
        //         }
        //     }
        // }
        if(ransomNote.length()>magazine.length()){
            return false;
        }

        int[] arr = new int[26];

        for(char c: magazine.toCharArray()){
            arr[c-'a']++;
        }

        for(char c: ransomNote.toCharArray()){
            arr[c-'a']--;
            if(arr[c-'a']<0){
                return false;
            }
        }

        return true;
    }
}