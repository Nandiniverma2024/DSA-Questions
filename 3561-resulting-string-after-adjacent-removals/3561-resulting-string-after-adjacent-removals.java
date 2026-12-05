class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);

            if(sb.length() > 0){
                char prev = sb.charAt(sb.length()-1);

                if(Math.abs(ch-prev) == 1 ||
                   (ch=='a' && prev=='z') ||
                   (ch=='z' && prev=='a')){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }

            sb.append(ch);
        }

        return sb.toString();
    }
}