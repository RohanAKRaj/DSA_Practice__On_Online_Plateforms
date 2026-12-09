class Solution {
    String firstAlphabet(String s) {
        StringBuilder sb = new StringBuilder();
        sb.append(s.charAt(0));
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch==' ') sb.append(s.charAt(i+1));
        }
        return sb.toString();
        
    }
};