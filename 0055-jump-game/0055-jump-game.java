import java.util.*;

class Solution {
    public boolean canJump(int[] nums) {

        ArrayList<Integer> arr = new ArrayList<>();

        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == 0 && i != nums.length-1) {
                arr.add(i);
            }
        }

        while(!arr.isEmpty()) {

            int idx = arr.remove(arr.size()-1);
            int pos = idx-1;
            boolean canCross = false;

            while(pos >= 0) {
                if(nums[pos] > idx-pos) {
                    canCross = true;
                    break;
                }
                pos--;
            }

            if(!canCross) {
                return false;
            }
        }

        return true;
    }
}