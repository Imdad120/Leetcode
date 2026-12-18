class Solution {
    public String gcdOfStrings(String str1, String str2) {
        int m = str1.length();
        int n = str2.length();

        if(!(str1 + str2).equals(str2 + str1)){
            return "";
        }

        int gcd = gcd(m,n);
        return str1.substring(0,gcd);
    }

    public int gcd(int a , int b){
        if( b == 0){
            return a;
        }
         return gcd(b,a % b);
    }
}