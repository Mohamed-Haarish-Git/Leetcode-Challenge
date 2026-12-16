
import java.util.*;

class Solution {

    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();

        permutation(0, nums, ans);

        return ans;
    }

    static void permutation(int index, int[] nums,
                            List<List<Integer>> ans) {

        // Base case
        if (index == nums.length) {

            List<Integer> list = new ArrayList<>();

            for (int num : nums) {
                list.add(num);
            }

            ans.add(list);
            return;
        }

        for (int i = index; i < nums.length; i++) {

            // Swap
            swap(nums, index, i);

            // Recursive call
            permutation(index + 1, nums, ans);

            // Backtracking
            swap(nums, index, i);
        }
    }

    static void swap(int[] nums, int first, int second) {

        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }
}
