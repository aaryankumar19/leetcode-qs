class Solution {
    public List<String> letterCombinations(String digits) {
        char[][] arr = {
            {'a', 'b', 'c'},
            {'d', 'e', 'f'},
            {'g', 'h', 'i'},
            {'j', 'k', 'l'},
            {'m', 'n', 'o'},
            {'p', 'q', 'r', 's'},
            {'t', 'u', 'v'},
            {'w', 'x', 'y', 'z'}
        };

        int n = digits.length();

        List<String> ans = new ArrayList<>();

        combinations(digits, 0, new StringBuilder(), ans, arr);

        return ans;
    }

    void combinations(String digits, int len, StringBuilder temp, List<String> ans, char[][] arr){
        if(len==digits.length()){
            ans.add(temp.toString());
            return;
        }

        char[] letters = arr[digits.charAt(len)-'2'];
        for(char letter: letters){
            temp.append(letter);
            combinations(digits, len+1, temp, ans, arr);
            temp.deleteCharAt(temp.length()-1);
        }
    }
}