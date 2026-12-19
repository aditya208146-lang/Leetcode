class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int l = s.length();
        StringBuilder ans = new StringBuilder();
        for(int i=0; i<n; i++){
            ans.append(words[i]);
            
            int m = ans.length();
            if(m==l){
                if(s.equals(ans.toString())){
                    return true;
                }else{
                    return false;
                }
            } 
        }
        return false;
    }
}