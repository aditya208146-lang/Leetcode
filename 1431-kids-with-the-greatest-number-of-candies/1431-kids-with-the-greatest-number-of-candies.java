class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> arr = new ArrayList<>();
        int l = candies[0];
        int n = candies.length;
        for(int i=0; i<candies.length; i++){
            if(candies[i]>l){
                l = candies[i];
            }
        }
        for(int i = 0; i<candies.length; i++){
            candies[i] = candies[i] + extraCandies;
            if(candies[i]>=l){
                arr.add(true);
            }else{
                arr.add(false);
            }
        }
        return arr;
    }
}