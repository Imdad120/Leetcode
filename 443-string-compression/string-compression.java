class Solution {
    public int compress(char[] chars) {
        int i = 0;
        int j = 0;
        int index = 0;
        while (i < chars.length) {
            int count = 0;
            while (j < chars.length && chars[i] == chars[j]) {
                count++;
                j++;
            }
            chars[index++] = chars[i];

            if (count > 1) {
                String s = String.valueOf(count);
                for (int k = 0; k < s.length(); k++) {
                    chars[index++] = s.charAt(k);
                }
            }
            i = j ;
        }
        return index;
    }
}