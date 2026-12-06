class Solution {
    public String solution(int age) {
        StringBuilder answer = new StringBuilder();
        String ageStr = String.valueOf(age);
        
        for (int i = 0; i < ageStr.length(); i++) {
            // 숫자 문자('0'~'9')에 49를 더하면 알파벳('a'~'j')이 됨
            char ch = (char) (ageStr.charAt(i) + 49);
            answer.append(ch);
        }
        
        return answer.toString();
    }
}
