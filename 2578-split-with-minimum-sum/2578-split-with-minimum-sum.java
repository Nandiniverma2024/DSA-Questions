class Solution {
    public int splitNum(int num) {
        ArrayList<Integer> li=new ArrayList<>();
        while(num>0){
            int ld=num%10;
            li.add(ld);
            num/=10;
        }

        Collections.sort(li);
        int num1=0, num2=0;
        for(int i=0; i<li.size(); i++){
            if(i%2==0){
                num1=num1*10+li.get(i);
            }else{
                num2=num2*10+li.get(i);
            }
        }

        return num1+num2;
    }
}