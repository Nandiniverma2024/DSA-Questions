class Solution {
    public String replaceDigits(String s) {
        char arr[]=s.toCharArray();
        int n=arr.length;
        for(int i=0; i<n-1; i+=2){
            char ch=arr[i];
            char nextCh=(char)(ch+arr[i+1]-'0');
            arr[i+1]=nextCh; //replace digit at i+1 index with calculated character
        }
        return new String(arr);
    }
}