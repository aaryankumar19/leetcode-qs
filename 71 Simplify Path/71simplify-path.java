class Solution {
    public String simplifyPath(String path) {
        String[] arr = path.split("/");

        Stack<String> s = new Stack<>();
        System.out.println(arr.length);

        for(String str: arr){
            System.out.println(str);
            if(str.isBlank()){
                continue;
            }
            else if(str.equals(".")){
                continue;
            }
            else if(str.equals("..")){
                if(!s.empty()){
                    s.pop();
                }
            }
            else if(str.equals("//") || str.equals("///")){
                continue;
            }
            else{
                s.push(str);
            }
        }

        Stack<String> temp = new Stack<>();
        while(!s.empty()){
            temp.push(s.pop());
        }

        StringBuilder newStr = new StringBuilder("/");

        while(!temp.empty()){
            newStr.append(temp.pop());
            if(!temp.empty()){
                newStr.append("/");
            }
        }

        return newStr.toString();
    }
}