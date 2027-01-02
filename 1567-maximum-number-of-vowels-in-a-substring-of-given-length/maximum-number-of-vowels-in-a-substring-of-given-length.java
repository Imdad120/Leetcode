class Solution {
    public int maxVowels(String s, int k) {
        int i = 0;
        int j = k;
        int count = 0;
        while (i < k) {
            if ("aeiou".contains(String.valueOf(s.charAt(i)))) {
                count++;
            }
            i++;
        }
        int maxCount = count;
        i = 0;
        while (j < s.length()) {
            if ("aeiou".contains(String.valueOf(s.charAt(i)))) {
                count--;
            }
            if ("aeiou".contains(String.valueOf(s.charAt(j)))) {
                count++;
            }

            maxCount = Math.max(maxCount, count);
            i++;
            j++;
        }
        return maxCount;
    }
}