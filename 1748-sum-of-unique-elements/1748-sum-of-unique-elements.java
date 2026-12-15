class Solution {
    public int sumOfUnique(int[] nums) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        int ans = 0;
        for(int num: nums){
            mp.put(num, mp.getOrDefault(num, 0)+1);
        }
        for(int key: mp.keySet()){
            if(mp.get(key)==1){
                ans +=key;
            }
        }
        return ans;
    }
}