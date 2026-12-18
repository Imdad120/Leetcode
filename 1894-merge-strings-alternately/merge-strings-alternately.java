
class Solution {
    public String mergeAlternately(String a, String b) {

        StringBuilder ans = new StringBuilder();

        int i = 0;
        int j = 0;

        while(i < a.length() && j < b.length()) {
            ans.append(a.charAt(i));
            ans.append(b.charAt(j));

            i++;
            j++;
        }

        while(i < a.length()) {
            ans.append(a.charAt(i));
            i++;
        }

        while(j < b.length()) {
            ans.append(b.charAt(j));
            j++;
        }

        return ans.toString();
    }
}
