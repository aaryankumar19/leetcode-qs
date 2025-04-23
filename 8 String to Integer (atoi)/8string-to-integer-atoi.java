class Solution {
    public int myAtoi(String s) {
        String str = new String(s.trim());
        int len = str.length();
        boolean isNegative = false;
        int num=0;int digit=0;boolean changed=false;
        for(int i=0; i<len;i++){
            if(str.charAt(0)=='-'){
                isNegative = true;
            }
            if(!Character.isDigit(str.charAt(0)) && str.charAt(0)!='-' && str.charAt(0)!='+'){
                break;
            }
            if(i==1){
                if(!Character.isDigit(str.charAt(i))){
                    break;
                }
                if(str.charAt(0)=='.'){
                    break;
                }
            }
            if(!Character.isDigit(str.charAt(i)) && changed){
                break;
            }
            if(Character.isDigit(str.charAt(i))){
                digit = Character.getNumericValue(str.charAt(i));
                if(isNegative){
                    digit = -digit;
                }
                if (num > Integer.MAX_VALUE / 10 || (num == Integer.MAX_VALUE / 10 && digit > 7)){num=Integer.MAX_VALUE;break;}
                if (num < Integer.MIN_VALUE / 10 || (num == Integer.MIN_VALUE / 10 && digit < -8)){num=Integer.MIN_VALUE;break;}
                num = num*10+digit;
                changed = true;
            }
        }
        return num;
    }
}