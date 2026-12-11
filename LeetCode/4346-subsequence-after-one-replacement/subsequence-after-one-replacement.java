class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        if(s.length() > t.length())return false ; 

        int j = 0 , k = 0 , n = s.length(); 

        for(int i = 0 ; i < t.length() ; i++){

            if(k < n && s.charAt(k) == t.charAt(i))k++ ; 

            k = Math.max(k , j+1 );

            if(j < n && s.charAt(j) == t.charAt(i))j++ ; 

            if(k == n) return true ; 

        }

        return false ;  

    }
}