import java.util.*;

class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        boolean[] used = new boolean[nums.length];

        backtrack(nums, new ArrayList<>(), result, used);

        return result;
    }

    private void backtrack(int[] nums,
                           List<Integer> temp,
                           List<List<Integer>> result,
                           boolean[] used) {

        // If permutation is complete
        if (temp.size() == nums.length) {
            result.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            // Skip already used elements
            if (used[i]) {
                continue;
            }

            // Skip duplicates
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
                continue;
            }

            // Choose element
            used[i] = true;
            temp.add(nums[i]);

            // Explore
            backtrack(nums, temp, result, used);

            // Backtrack
            temp.remove(temp.size() - 1);
            used[i] = false;
        }
    }
}
