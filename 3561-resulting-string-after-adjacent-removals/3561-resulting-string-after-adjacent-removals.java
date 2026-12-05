class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if(sb.length() == 0) {
                sb.append(ch);
            } else {
                char prev = sb.charAt(sb.length()-1);
                if((Math.abs(prev - ch) == 1|| (prev == 'a' && ch == 'z') || (prev == 'z' && ch == 'a'))) {
                    sb.deleteCharAt(sb.length()-1);
                } else {
                    sb.append(ch);
                }
            }
        }
        return sb.toString();
    }
}