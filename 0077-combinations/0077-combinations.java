class Solution {
    public void fun(int[] arr, int k, int index,  ArrayList<Integer> list, List<List<Integer>> ans){
    
        if(list.size() == k){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i = index; i < arr.length; i++){
            list.add(arr[i]);
            fun(arr, k, i+1, list, ans);
            list.remove(list.size() - 1);
        }

    }
    public List<List<Integer>> combine(int n, int k) {
    int[] arr = new int[n];
    for(int i = 0; i < n; i++){
        arr[i] = i + 1;
    }
        List<List<Integer>> ans = new ArrayList<>();
        fun(arr, k, 0, new ArrayList<>(), ans);
        return ans;
    }
}