class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        List<Integer> ans=new ArrayList<>();
        HashMap<Integer, Integer> mp=new HashMap<>();
        for(int num:bulbs){
            mp.put(num, mp.getOrDefault(num , 0) + 1 );
        }
       for (int key : mp.keySet()) {
            if (mp.get(key) % 2 != 0) {
                ans.add(key);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}