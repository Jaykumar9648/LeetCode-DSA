class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
           String ans[] = new String[n];
        HashMap<String, Integer> mp=new HashMap<>();
        for(String ch:arr){
           mp.put(ch, mp.getOrDefault(ch,0)+1);
        }
            int j = 0;
       for(String key:arr){
           if(mp.get(key)==1){
            ans[j]=key;
            j++;
           }
       }
        if (k <= j) {
            return ans[k - 1];
        }

        return "";
         }
}