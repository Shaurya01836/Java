class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder() ; 

        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i) ; 

            if(i % 2 == 1){
                str.append((char)((int)((ch - '0') + s.charAt(i-1)))) ; 
            }else {
                str.append(ch) ; 
            }
        }

        return str.toString() ; 
    }
}