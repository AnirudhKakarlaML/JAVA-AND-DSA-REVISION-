// TUF Foundation Sprint - Basic hashing (in progress)
// Problem idea: given an array and q queries, print how many times each queried number appears

import java.util.*;

// ---------- Approach 1: Brute force ----------
// For every query, scan the whole array and count matches
/*import java.util.Scanner;

public class Hashing {

    // Counts how many times num appears in arr -> O(n) for every call
    public static int frq(int[] arr, int num) {
        int cnt = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                cnt++;
            }
        }
        return cnt;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the number of queries: ");
        int Queries = sc.nextInt();

        while (Queries != 0) {

            System.out.print("Enter the number to search: ");
            int num = sc.nextInt();

            System.out.println("Frequency of " + num + " = " + frq(arr, num));

            Queries--;
        }

        sc.close();
    }
}*/
//Time Complexity - o[n] + o[qxn]
// O(n) to read the array + O(n) per query x q queries = O(n + q*n) -> O(q*n)
// With n = 10^5 and q = 10^5 that's 10^10 operations -> far too slow (TLE)
// Space: O(1) extra

//Number Hashing
// ---------- Approach 2: Hashing with an array (pre-compute, then fetch) ----------
// Idea: count every number ONCE in a hash array where index = the number,
//       value = how many times it appears. Then each query is just hash[num].
// Example: arr = {1, 3, 2, 1, 3} -> hash = [0, 2, 1, 2]  (index 1 -> 2 times, 2 -> 1, 3 -> 2)
//          query 1 -> 2 | query 3 -> 2 | query 4 -> 4 > max -> "Num Not Found"
// Time: O(n) to pre-compute + O(1) per query = O(n + q)
// Space: O(max) for the hash array

class Hashing{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Size Of Array :- ");
        int size = sc.nextInt();
        int[]arr = new int[size];
        int max = Integer.MIN_VALUE; // track the largest element to size the hash array
        System.out.println("Enter The Elements Of The Array :- ");
        for(int i = 0 ; i < size ; i++){
            arr[i] = sc.nextInt();
            max = Math.max(max, arr[i]);
        }
        int[]hash = new int[max+1]; // indexes 0..max, so size max + 1
        for(int i = 0 ; i < arr.length ; i++){
            hash[arr[i]]++; // PRE-COMPUTE: one more occurrence of arr[i]
        }
        System.out.println("Enter The Number Of Queries");
        int Queries = sc.nextInt();
        while(Queries!=0){
            System.out.println("Enter Number To Of Which You Want Frequency :- ");
            int num = sc.nextInt();
            if(num >  max){ // index would be outside the hash array
                System.out.println("Num Not Found");
            }
            else{
                System.out.println(hash[num]); // FETCH: O(1) per query (0 if never seen)
            }
            Queries--;
        }

        // Limits of array hashing (good to know for the next step):
        // 1. Negative numbers crash it: hash[-3] -> ArrayIndexOutOfBoundsException
        //    (same for a negative query, because only num > max is checked)
        // 2. If max is huge (e.g. 10^9), new int[max+1] needs too much memory.
        //    An int array can go up to about 10^6 inside a method and about 10^7
        //    as a global (static) array.
        // -> For negatives or very large values, use a HashMap<Integer, Integer> instead
        //    (key = number, value = frequency).

    }
}
