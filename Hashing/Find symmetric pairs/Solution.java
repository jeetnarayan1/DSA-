import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class Solution {

    static int[][] findSymmetricPairs(int[][] arr) {
        
        int n = arr.length;
        List<int[]> result = new ArrayList<>();
        
        HashMap<Integer, Integer> hash = new HashMap<>();

        // Traverse all pairs
        for (int i = 0; i < n; i++) {
            int first = arr[i][0];
            int second = arr[i][1];

            // If reverse pair exists in hash, it's symmetric
            if (hash.containsKey(second) && 
                hash.get(second) == first) {
                result.add(new int[]{second, first});
            } else {
                // Store the current pair in hash
                hash.put(first, second);
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
