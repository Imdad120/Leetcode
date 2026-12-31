class Solution {
    public double findMaxAverage(int[] nums, int k) {

        int i = 0;
        int j = k;
        int maxSum = 0;
        while(i < k) {
            maxSum += nums[i];
            i++;
        }

        int sum = maxSum;

        while(j < nums.length) {

            sum -= nums[j-k];
            sum += nums[j];

            maxSum = Math.max(maxSum, sum);

            j++;
        }

        return (double) maxSum / k;
    }
}