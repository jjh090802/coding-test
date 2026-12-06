class Solution {
    public String solution(int age) {
        StringBuilder answer = new StringBuilder();
        String ageStr = String.valueOf(age);
        
        for (int i = 0; i < ageStr.length(); i++) {
            char ch = (char) (ageStr.charAt(i) + 49);
            answer.append(ch);
        }
        
        return answer.toString();
    }
}
