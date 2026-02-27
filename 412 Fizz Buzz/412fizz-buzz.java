class Solution {
    public List<String> fizzBuzz(int n) {
        // List<String> answer = new ArrayList<>();
        String[] answer = new String[n];
        for (int i=1; i<=n; i++){
            if(i%3==0 && i%5==0){
                answer[i-1] = "FizzBuzz";
            }
            else if(i%3==0){
                answer[i-1] = "Fizz";
            }
            else if(i%5==0){
                answer[i-1] = "Buzz";
            }
            else{
                String s1 = String.valueOf(i);
                answer[i-1] = s1;
            }
        }
        return Arrays.asList(answer);
    }
}