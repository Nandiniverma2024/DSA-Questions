class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        sb.append(words[0]);
        if(sb.toString().equals(s)){
            return true;
        }
        for(int i=1; i<words.length; i++){
            if(sb.toString().equals(s)){
                return true;
            }else{
                sb.append(words[i]);
            }
        }
        if(sb.toString().equals(s)){
            return true;
        }
        return false;
    }
}