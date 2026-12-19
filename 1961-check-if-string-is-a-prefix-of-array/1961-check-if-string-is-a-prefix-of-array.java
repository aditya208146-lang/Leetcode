class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int l = s.length();
        String ans = "";
        for(int i=0; i<n; i++){
            ans = ans+words[i];
            int m = ans.length();
            if(m==l){
                if(s.equals(ans)){
                    return true;
                }else{
                    return false;
                }
            } 
        }
        return false;
    }
}