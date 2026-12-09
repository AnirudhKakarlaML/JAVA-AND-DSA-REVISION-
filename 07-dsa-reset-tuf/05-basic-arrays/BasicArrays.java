// TUF Foundation Sprint - Basic arrays
// Run: java BasicArrays.java
// The other basic array problems get added here as methods

class Solution {

    // Sum of Array Elements
    // Idea: walk through the array once, add every element to a running total
    // Example: arr = {1, 2, 3, 4, 5} -> 15
    // Time: O(n)  - one pass over n elements
    // Space: O(1) - only one extra variable (sum_arr)
    public int sum(int arr[], int n) {
        int sum_arr = 0;
        for(int i = 0 ; i < n ; i++){
            sum_arr += arr[i];
        }
        return sum_arr;
        // Note: if elements can be large (up to 10^9) and there are many of them,
        // the total can overflow int -> then use long sum_arr and return long
    }

    public static void main(String[] args) {
        Solution sl = new Solution();
        int arr[] = {1, 2, 3, 4, 5};
        System.out.println("Sum = " + sl.sum(arr, arr.length)); // 15
    }
}
