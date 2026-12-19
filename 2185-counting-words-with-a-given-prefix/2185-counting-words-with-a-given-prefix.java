class Solution {
    public int prefixCount(String[] words, String pref) {
        int n=words.length;
        long cnt=0;
        for(int i=0; i<n; i++){
            if(isPref(words[i], pref)){
                cnt++;
            }
        }
        return (int)cnt;
    }
    public boolean isPref(String word, String pref){
        if(word.length()<pref.length()){
            return false;
        }
        for(int i=0; i<pref.length(); i++){
            if(pref.charAt(i)!=word.charAt(i)){
                return false;
            }
        }
        return true;
    }
}