class Solution {
    public String digitSum(String s, int k) {
        while(s.length() > k) {
            StringBuilder res = new StringBuilder();

            for(int i = 0; i < s.length(); i += k) {
                String sub = s.substring(i, Math.min(i+k, s.length()));
                res.append(sum(sub));
            }

            s = res.toString();
        }

        return s;
    }

    int sum(String s) {
        int sum = 0;

        for(int i = 0; i < s.length(); i++) {
            sum += s.charAt(i) - '0';
        }

        return sum;
    }
}