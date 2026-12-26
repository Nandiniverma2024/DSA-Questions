class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n=101;
        boolean flag[]=new boolean[n];
        List<Integer> li=new ArrayList<>();

        for(int i=0; i<bulbs.size(); i++){
            flag[bulbs.get(i)]=!flag[bulbs.get(i)]; //t->f and f->t
        }

        for(int i=0; i<flag.length; i++){
            if(flag[i] == true){
                li.add(i); //index yha el ko represent kr rha h
            }
        }

        return li;
    }
}