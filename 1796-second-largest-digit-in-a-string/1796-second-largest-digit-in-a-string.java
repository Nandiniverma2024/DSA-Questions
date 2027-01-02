
class Solution {
    public int secondHighest(String s) {
        int lar = -1, sL = -1;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(Character.isDigit(ch)) {
                int num = ch - '0';

                if(num > lar) {
                    sL = lar;
                    lar = num;
                }
                else if(num < lar && num > sL) {
                    sL = num;
                }
            }
        }

        return sL;
    }
}
