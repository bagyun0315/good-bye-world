class Solution {
    public int solution(int n, int k) {
        
        int yamoney = 12000;
        int drink = 2000;
        int answer = 0;
        
        answer = yamoney * n + drink * k;
        int discount = n / 10 * drink;
        
        answer -= discount;
        
        return answer;
    }
}