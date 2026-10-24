class Solution {
    public int countMagicalPairs(String s) {
        int n = s.length();
        int count=0;

        for(int j=0; j<n; j++){
            // use left and right arrays to optimize it.
            // My wonderful o(n^3) failed in the last 12th test case
            
            long[] left = new long[27];
            long[] right = new long[27];

            boolean[] arr = new boolean[26];
            int d=0;

            for(int i=j; i>=0; i--){
                int c = s.charAt(i)-'a';
                if(!arr[c]){
                    arr[c] = true;
                    d++;
                }
                left[d]++;
            }

            arr = new boolean[26];
            d = 0;
            for(int k=j+1; k<n; k++){
                int c = s.charAt(k)-'a';
                if(!arr[c]){
                    arr[c] = true;
                    d++;
                }
                right[d]++;
            }

            for(int z=1; z<=26; z++){
                count+=left[z]*right[z];
            }
            
            // for(int j=i; j<n-1; j++){
            //     if(arr1[s.charAt(j)-'a']++==0){
            //         c1++;
            //     }
            //     int[] arr2 = new int[26];
            //     int c2 = 0;
            //     for(int k=j+1; k<n; k++){
            //         if(arr2[s.charAt(k)-'a']++==0){
            //             c2++;
            //         }
            //         if(c1==c2){
            //             count++;
            //         }
            //     }
            // }
        }

        return count;
    }
}