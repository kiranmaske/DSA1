class Palindrom {
    public List<List<String>> partition(String s) {
        List<List<String>> res=new ArrayList<>();
        List<String> dup=new ArrayList<>();
        solve(s,0,res,dup);
        return res;
    }
    public void solve(String s,int ind,List<List<String>> res,List<String> dup){
        if(ind==s.length()){
            res.add(new ArrayList<>(dup));
            return;
        }
        for(int i=ind;i<s.length();i++){
           
           if (isPalindrome(s, ind, i)) {
                dup.add(s.substring(ind,i+1));
                solve(s,i+1,res,dup);
                dup.remove(dup.size()-1);
            }
        }
    }
    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }
}
