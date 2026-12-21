class Solution {
    public List<String> letterCombinations(String digits) {
        //your code goes here
        List<String> ans = new ArrayList<>();
        if(digits.isEmpty()){
            return ans;
        }
        lc("", digits, ans);
        return ans;
    }
    public void lc(String p, String up, List<String> list){
        if(up.isEmpty()){
           list.add(p);
           return;
        }
        int digits = up.charAt(0) - '0';
        if(digits == 7){
            for(int i = (digits - 2) * 3; i <= ((digits * 3) - 4) + 1; i++){
                char ch = (char)('a' + i);
                lc(p + ch, up.substring(1), list);
            }
        }
        if(digits == 8){
            for(int i = ((digits - 2) * 3) + 1; i <= ((digits * 3) - 4) + 1; i++){
                 char ch = (char)('a' + i);
                lc(p + ch, up.substring(1), list);
            }
        }
        if(digits == 9){
            for(int i = ((digits - 2) * 3) + 1; i <= ((digits * 3) - 4) + 2; i++){
                 char ch = (char)('a' + i);
                lc(p + ch, up.substring(1), list);
            }
        }
        if(digits == 2 || digits == 3 || digits == 4 || digits == 5 || digits == 6){
        for(int i = (digits - 2) * 3; i <= (digits * 3) - 4; i++){
             char ch = (char)('a' + i);
            lc(p + ch, up.substring(1), list);
        }
        }
        return;
    }
}