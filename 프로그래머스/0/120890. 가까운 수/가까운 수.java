class Solution {
    public int solution(int[] array, int n) {
        // 첫 번째 원소를 기준으로 초기화
        int answer = array[0];
        int minDiff = n - array[0];
        if (minDiff < 0) {
            minDiff = -minDiff; // 음수일 경우 부호를 바꿔 절댓값 계산
        }

        // 두 번째 원소부터 끝까지 순회
        for (int i = 1; i < array.length; i++) {
            // 현재 원소와 n의 차이(절댓값) 직접 계산
            int diff = n - array[i];
            if (diff < 0) {
                diff = -diff;
            }

            // 1. 기존 최소 차이보다 현재 차이가 더 작으면 무조건 갱신
            if (diff < minDiff) {
                minDiff = diff;
                answer = array[i];
            } 
            // 2. 차이가 같다면, 더 작은 수로 갱신
            else if (diff == minDiff) {
                if (array[i] < answer) {
                    answer = array[i];
                }
            }
        }

        return answer;
    }
}
