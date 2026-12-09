class Solution {
    public char maxOccurringChar(String s) {
        int [] arr = new int[26];
        int max = 0;
        for(char ch : s.toCharArray()){
            arr[ch-'a']++;
            max = Math.max(arr[ch-'a'], max);
        }
        
        for(int i=0; i<26; i++){
            if(max==arr[i]) return (char)('a'+i);
        }
        return 'a';
    }
}