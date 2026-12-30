class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
           String ans[] = new String[n];
        HashMap<String, Integer> mp=new HashMap<>();
        for(String ch:arr){
           mp.put(ch, mp.getOrDefault(ch,0)+1);
        }
       for(String ch:arr){
        if(mp.get(ch)==1){
            k--;
            if(k==0){
                return ch;
            }
        }
       }


        return "";
         }
}