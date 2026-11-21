class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n = rain.length;
        String arr[] = new String[n];
        int alice=0;
        int bob=0;
        
        for(int i=0;i<n;i++){
            if(i<n-1){
                if(rain[i]==1 && rain[i+1]==1){
                    if(bob==alice){
                        arr[i] = "Alice";
                        alice++;
                        continue;
                    }
                    if(alice>bob){
                        arr [i] = "Bob";
                        bob++;
                        continue;
                    }
                    if(bob>alice){
                        alice++;
                        arr[i] = "Alice";
                        continue;
                    }
                }
                else if(rain[i]==1 && rain[i+1]==0){
                    bob++;
                    arr[i] = "Bob";
                }
                else if(rain[i]==0){
                    arr[i] = "None";
                }
            }
            else if(rain[i]==1){
                bob++;
                arr[i] = "Bob";
            }
            else if(rain[i]==0){
                arr[i] = "None";
            }
        }

        return arr;
    }
}