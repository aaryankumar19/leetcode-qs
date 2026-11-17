class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();

        generate(ans, n, n, new StringBuilder());

        return ans;
    }

    void generate(List<String> ans, int l, int r, StringBuilder sb){
        if(l==0 && r==0){
            ans.add(sb.toString());
        }

        if(l>0){
            sb.append("(");
            generate(ans, l-1, r, sb);
            sb.deleteCharAt(sb.length()-1);
        }
        if(r>l){
            sb.append(")");
            generate(ans, l, r-1, sb);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}