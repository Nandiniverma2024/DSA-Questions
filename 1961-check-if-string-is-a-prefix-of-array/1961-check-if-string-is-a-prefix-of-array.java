class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String newStr="";
        for(String word:words){
            newStr += word;

            if(newStr.equals(s)){
                return true;
            }        
        }
        return false;
    }
}