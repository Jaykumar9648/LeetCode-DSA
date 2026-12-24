class Solution {
    public long appealSum(String s) {

        long ans = 0;
        int[] last = new int[26];
        Arrays.fill(last, -1);
        int n = s.length();
        for (int i = 0; i < s.length(); i++) {

            int index = s.charAt(i) - 'a';
            long left = i - last[index];
            long right = n - i;
            ans += left * right;
            last[index] = i;
        }

        return ans;
    }
}