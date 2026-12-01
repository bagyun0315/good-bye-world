class Solution {
    public int solution(int a, int b) {
        int answer = 0;
        int num = 0;
        int num2 = 0;
        String result;
        String result2;
        
        String s = String.valueOf(a);
        String d = String.valueOf(b);
        
        result = s+d;
        result2 = d+s;
        
        num = Integer.parseInt (result);
        num2 = Integer.parseInt (result2);
        
        answer = Math.max(num, num2);
        
        
        return answer;
    }
}