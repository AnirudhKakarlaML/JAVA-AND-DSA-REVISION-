// TUF Foundation Sprint - Basic arrays (4 required problems)
// Run: java BasicArrays.java

class Solution {

    // 1. Sum of Array Elements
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

    // 2. Count of Odd Numbers in Array
    // Idea: a number is odd if it leaves a remainder when divided by 2
    // Example: arr = {1, 2, 3, 4, 5} -> 3 (1, 3, 5)
    // Use != 0, not == 1: in Java -3 % 2 is -1, so "== 1" would miss negative odd numbers
    // Time: O(n) | Space: O(1)
    public int countOdd(int[] arr, int n) {
        int odd = 0;
        for(int i = 0 ; i < n ; i++){
            if(arr[i] % 2 != 0){
                odd++;
            }
        }
        return odd;
    }

    // 3. Reverse an Array (in place, two pointers)
    // Idea: swap first & last, then move both pointers inward until they meet
    // Example: {1, 2, 3, 4, 5} -> {5, 4, 3, 2, 1}
    // Time: O(n) - n/2 swaps | Space: O(1) - only temp, no new array
    public void reverse(int[] arr, int n) {
        int i = 0;
        int j = n-1;
        while(i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        // FIXED: your print loop used arr[i] instead of arr[l], so it printed the
        // same middle element n times. Printing is now done in main instead, because
        // the TUF problem only asks to reverse in place (the judge checks the array).
    }

    // 4. Check if the Array is Sorted (non-decreasing)
    // Idea: if any element is bigger than the next one, it's not sorted
    // Example: {1, 2, 2, 5} -> true | {1, 3, 2} -> false
    // Starting i at 1 and comparing arr[i-1] with arr[i] avoids going out of bounds
    // Time: O(n) | Space: O(1)
    boolean arraySortedOrNot(int[] arr, int n) {
        for(int i = 1 ; i < n ; i++){
            if(arr[i-1] > arr[i]){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Solution sl = new Solution();
        int arr[] = {1, 2, 3, 4, 5};

        System.out.println("Sum = " + sl.sum(arr, arr.length));                     // 15
        System.out.println("Odd count = " + sl.countOdd(arr, arr.length));          // 3
        System.out.println("Sorted? " + sl.arraySortedOrNot(arr, arr.length));      // true

        sl.reverse(arr, arr.length);
        System.out.println("Reversed = " + java.util.Arrays.toString(arr));         // [5, 4, 3, 2, 1]
        System.out.println("Sorted? " + sl.arraySortedOrNot(arr, arr.length));      // false
    }
}
