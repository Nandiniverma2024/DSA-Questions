class Solution {
    public int countPrefixes(String[] words, String s) {
        int cnt=0;
        for(int i=0; i<words.length; i++){
            if(isPrefix(words[i], s)){
                cnt++;
            }
        }
        return cnt;
    }
    public boolean isPrefix(String word, String s){
        if(word.length()>s.length()){
            return false;
        }
        for(int i=0; i<word.length(); i++){
            if(word.charAt(i)!=s.charAt(i)){
                return false;
            }
        }
        return true;
    }
}