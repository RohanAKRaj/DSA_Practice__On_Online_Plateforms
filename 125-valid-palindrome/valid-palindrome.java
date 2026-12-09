class Solution {
    public boolean isPalindrome(String s) {
        // remove the unwanted characters
        String s_clean = s.replaceAll("[^a-zA-Z0-9]", "");
        // all lower case
        s_clean = s_clean.toLowerCase();

        // algorithm:-
        int i = 0;
        int j = s_clean.length()-1;
        while(i<j){
            if(s_clean.charAt(i++)!=s_clean.charAt(j--)){
                return false;
            }
        }
        return true;
        
    }
}