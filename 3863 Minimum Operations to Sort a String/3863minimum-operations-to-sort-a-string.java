class Solution {
    public int minOperations(String s) {
        int n = s.length();
        boolean sorted = true;

        // use to track max and min char
        char mx = 'a';
        char mn = 'z';

        for(int i=0;i<n;i++){
            char c = s.charAt(i);
            mx = (char) Math.max(mx, c);
            mn = (char) Math.min(mn, c);

            if(i>0 && s.charAt(i-1)>c){
                sorted = false;
            }
        }

        if(sorted){
            return 0;
        }

        if(n==2){
            return -1;
        }

        // in this case sort the substring from 1 to n-1, which will be in 1 step
        if(s.charAt(0)==mn || s.charAt(n-1)==mx){
            return 1;
        }

        // two operations if smallest or largest lies in middle
        for(int i=1;i<n-1;i++){
            if(s.charAt(i)==mx || s.charAt(i)==mn){
                return 2;
            }
        }

        return 3;

    }
}