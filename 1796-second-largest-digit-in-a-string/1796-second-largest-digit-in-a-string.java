class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secondmax = -1;

        for(char ch: s.toCharArray()){
            if(!Character.isDigit(ch)) continue;
            int num = ch - '0';
            if(max < num){
                secondmax = max;
                max = num;
            } else if(num < max && secondmax < num){
                secondmax = num;
            }
        }
        return secondmax;
    }
}