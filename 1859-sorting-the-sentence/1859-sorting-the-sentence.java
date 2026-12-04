class Solution {
    public String sortSentence(String s) {
        String arr[]=s.split(" ");
        int n=arr.length;
        String res[]=new String[n];
        for(int i=0; i<n; i++){
            String st=arr[i];
            int len=st.length();       
            int idx=st.charAt(len-1)-'0';

            res[idx-1]=st.substring(0, len-1);
        }
        return String.join(" ", res);
    }
}