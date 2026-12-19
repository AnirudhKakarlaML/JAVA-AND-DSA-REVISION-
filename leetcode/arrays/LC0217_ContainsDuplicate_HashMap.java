import java.util.HashMap;

// LC 217 - Contains Duplicate (HashMap version)
// Return true if any value appears at least twice.
// Approach: count frequencies in a HashMap, then check if any count is > 1.
// Time: O(n)   Space: O(n)
// (The sorting version, LC0217_ContainsDuplicate.java, is O(n log n) time / O(1) extra space.)
public class LC0217_ContainsDuplicate_HashMap {
    static class Solution {
        public boolean containsDuplicate(int[] nums) {
            HashMap <Integer , Integer>map = new HashMap<>();
            for(int i = 0 ; i < nums.length ; i++){
                if(map.containsKey(nums[i])){
                    map.put(nums[i] , map.get(nums[i])+1);
                }
                else{
                    map.put(nums[i] , 1);
                }
            }
            for(int values : map.values()){
                if(values > 1){
                    return true;
                }
            }
            return false;
            // Faster idea: return true the moment containsKey() is true -
            // no need to finish counting (a HashSet works the same way).
        }
    }

    public static void main(String[] args) {
        Solution sl = new Solution();
        System.out.println(sl.containsDuplicate(new int[]{1, 2, 3, 1}));   // true
        System.out.println(sl.containsDuplicate(new int[]{1, 2, 3, 4}));   // false
    }
}
