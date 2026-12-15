class Solution {
    public int maximumWealth(int[][] accounts) {
        int maxr = accounts[0][0];
        for(int i = 0; i<accounts.length; i++){
            int cr = 0;
            for(int j = 0; j<accounts[i].length; j++){
                cr += accounts[i][j];
            }
            if(cr>maxr){
                maxr = cr;
            }
        }
        return maxr;
    }
}