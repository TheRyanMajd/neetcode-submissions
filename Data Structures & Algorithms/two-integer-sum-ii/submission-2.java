class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int start = 0;
        int end = numbers.length - 1;
        int[] answer = {start,end};
        boolean notFinished = true;
        while (notFinished) {

        
        if (target - numbers[end] > numbers[start]) {
            start++;
        } else if (target - numbers[end] < numbers[start]) {
            end--;
        } else {
            notFinished = false;
            answer[0] = start+1;
            answer[1] = end+1;
        }
        
        }
        return answer;
    }
}
