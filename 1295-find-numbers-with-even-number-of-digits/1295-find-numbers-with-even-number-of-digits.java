class Solution {
    public int findNumbers(int[] nums) {
        int n = nums.length;
        int[] cnt = new int[n];
        int ac = 0;
        for(int i = 0; i < n; i++) {
            int num = nums[i];
            while(num > 0) {
                int d = num % 10;
                cnt[i]++;
                num = num / 10;
            }
            if(cnt[i] % 2 == 0) {
                ac++;
            }
        }
        return ac;
    }
}