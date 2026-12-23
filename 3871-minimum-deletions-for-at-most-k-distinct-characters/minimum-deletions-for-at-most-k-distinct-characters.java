class Solution {
    public int minDeletion(String s, int k) { 
        int ans[]=new int[26];
        for(char ch:s.toCharArray()){
            ans[ch - 'a']++;
        }
           Arrays.sort(ans);
        ArrayList<Integer> res=new ArrayList<>();
        for(int f:ans){
            if(f>0){
                res.add(f);
            }
        }
        int count =0;
        int remove=res.size()-k;
        for(int i=0; i<remove; i++){
             count+=res.get(i); 
        }
        return count;
    }
}