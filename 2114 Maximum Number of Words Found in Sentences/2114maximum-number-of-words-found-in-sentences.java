class Solution {
    public int mostWordsFound(String[] sentences) {
        int res = 0;

        for(int i=0; i<sentences.length; i++){
            int spaces = 0;

            for(int j=0;j<sentences[i].length(); j++){
                if(sentences[i].charAt(j)==' '){
                    spaces++;
                }
            }

            if(sentences[i].length()==0){
                continue;
            }

            res = Math.max(res, spaces+1);
        }

        return res;
    }
}