class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> dubletter = new HashSet<>();

        for (int x : nums) {
            if (dubletter.contains(x)) {
                return true;
            }
            dubletter.add(x);
        }

        return false;
        

        
    }
}