class Solution {
    public boolean canAliceWin(int n) {
        boolean isAlice = true;
        int num=10;

        while(n>=num){
            if(isAlice){
                n-=num;
                isAlice=false;
            }
            else{
                n-=num;
                isAlice=true;
            }
            num--;
        }

        return !isAlice;
    }
}