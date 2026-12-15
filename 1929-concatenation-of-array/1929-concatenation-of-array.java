class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int m = n+n;
        int[] arr = new int[m];
        for(int i=0; i<m; i++){
            arr[i] = nums[i%n];
            if(i==n){
                arr[i]=nums[i%n];
            }
        }
        return arr;
    }
}