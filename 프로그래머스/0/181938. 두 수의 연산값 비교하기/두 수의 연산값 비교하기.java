class Solution {
    public int solution(int a, int b) {
        int answer = 0;
        int result = 2 * a * b;
        
        String result2 = Integer.toString(a);
        String result3 = Integer.toString(b);
        
        int result4 = Integer.parseInt(result2+result3);
        
        int result5 = Math.max (result, result4);
        return result5;
       }
    }
