class Solution {
    public int solution(int[] array) {
        int answer = 0;
        
        int[] count = new int[1000];
        
        for (int i = 0; i < array.length; i++) {
            int num = array[i];
            count[num]++;
        }
        
        int maxCount = 0;
        for (int i = 0; i < count.length; i++) {
            if (count[i] > maxCount) {
                maxCount = count[i];
            }
        }
        
        int sameCount = 0;
        for (int i = 0; i < count.length; i++) {
            if (count[i] == maxCount) {
                answer = i;
                sameCount++;
            }
        }
        
        if (sameCount > 1) {
            return -1;
        }
        
        return answer;
    }
}
