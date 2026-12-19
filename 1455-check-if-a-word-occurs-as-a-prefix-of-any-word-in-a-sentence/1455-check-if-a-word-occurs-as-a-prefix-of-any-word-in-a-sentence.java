class Solution {
    public int isPrefixOfWord(String sentence, String searchWord) {
        String words[]=sentence.split(" ");
        int n=words.length;
        for(int i=0; i<n; i++){
            if(isPrefix(words[i], searchWord)){
                return i+1;
            }
        }
        return -1;
    }
    public boolean isPrefix(String word, String s){
        if(word.length()<s.length()){
            return false;
        }
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)!=word.charAt(i)){
                return false;
            }
        }
        return true;
    }
}