class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(candidates);

        subseq(candidates, 0, target, ans, new ArrayList<>());

        return ans;
    }

    private void subseq(int[] arr, int index, int target,
                        List<List<Integer>> ans, ArrayList<Integer> list) {

        if (target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        if (index == arr.length || target < 0) {
            return;
        }

        // Pick
        if (arr[index] <= target) {
            list.add(arr[index]);

            subseq(arr, index + 1, target - arr[index], ans, list);

            list.remove(list.size() - 1);
        }

        // Not pick: skip all duplicate occurrences
        int next = index + 1;

        while (next < arr.length && arr[next] == arr[index]) {
            next++;
        }

        subseq(arr, next, target, ans, list);
    }
}