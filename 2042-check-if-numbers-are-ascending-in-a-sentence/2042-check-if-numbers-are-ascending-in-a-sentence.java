class Solution {
    public boolean areNumbersAscending(String s) {
        String arr[]=s.split(" ");
        int smallest=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(Character.isDigit(arr[i].charAt(0))){
                int num=Integer.parseInt(arr[i]);
                if(num > smallest){
                    smallest=num;
                }else{
                    return false;
                }
            }
        }
        return true;
    }
}