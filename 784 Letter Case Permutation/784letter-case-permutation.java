class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();

        generate(ans, 0, new StringBuilder(s));

        return ans;
    }

    void generate(List<String> ans, int i, StringBuilder sb){
        if(i==sb.length()){
            ans.add(sb.toString());
            return;
        }

        if(sb.charAt(i)>=48 && sb.charAt(i)<=57){
            generate(ans, i+1, sb);
            return;
        }

        generate(ans, i+1, sb);
        sb.setCharAt(i, toggleChar(sb.charAt(i)));
        generate(ans, i+1, sb);
        sb.setCharAt(i, toggleChar(sb.charAt(i)));
    }

    Character toggleChar(Character c){
        if(Character.isUpperCase(c)){
            return Character.toLowerCase(c);
        }
        else{
            return Character.toUpperCase(c);
        }
    }
}