import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Step 1: Calculate frequency
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Store frequencies
        List<Integer> list = new ArrayList<>(map.values());

        // Step 3: Sort frequencies
        Collections.sort(list);

        // Step 4: Remove smallest frequencies
        int deletions = 0;

        while (list.size() > k) {
            deletions += list.get(0);
            list.remove(0);
        }

        return deletions;
    }
}