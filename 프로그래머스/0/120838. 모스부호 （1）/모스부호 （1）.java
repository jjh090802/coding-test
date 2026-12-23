class Solution {
    public String solution(String letter) {
        String answer = "";
        
        String[] morse = {
            ".-", "-...", "-.-.", "-..", ".", "..-.",
            "--.", "....", "..", ".---", "-.-", ".-..",
            "--", "-.", "---", ".--.", "--.-", ".-.",
            "...", "-", "..-", "...-", ".--", "-..-",
            "-.--", "--.."
        };
        
        String[] words = letter.split(" ");
        
        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j < morse.length; j++) {
                if (words[i].equals(morse[j])) {
                    answer += (char)('a' + j);
                    break;
                }
            }
        }
        
        return answer;
    }
}
