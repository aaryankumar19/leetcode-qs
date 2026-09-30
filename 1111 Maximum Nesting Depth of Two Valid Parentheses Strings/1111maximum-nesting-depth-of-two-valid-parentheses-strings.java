class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        int track=0;
        int[] arr = new int[seq.length()];

        for(int i=0;i<seq.length();i++){
            if(seq.charAt(i)=='('){
                track++;
            }

            // if(track%2==0){
            //     s.push(1);
            // }
            // else{
            //     s.push(0);
            // }

            arr[i] = track%2;


            if(seq.charAt(i)==')'){
                track++;
            }

            
        }

        return arr;
    }
}