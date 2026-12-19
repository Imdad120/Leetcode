class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        ArrayList<Boolean> arr = new ArrayList<>();

        int max = Integer.MIN_VALUE;
        for(int i = 0; i< candies.length; i++){
            if(candies[i] > max ){
                max = candies[i];
            }
        }
      
        for(int i = 0 ; i< candies.length;i++){
            candies[i] += extraCandies;
            if(candies[i] >= max ){
                arr.add(true);
            }else{
                arr.add(false);
            }
            candies[i] -= extraCandies;
       }
       return arr;
    }
}