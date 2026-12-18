// TUF Foundation Sprint - Basic hashing, part 2
// Character hashing (256 and a-z), HashMap frequency counting,
// and the first required problem: Highest occurring element.
// Run: java CharHashingAndHashMap.java
// (Number hashing with an int array is in Hashing.java)

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

//Hashing Of All Characters
// Idea: every char is stored as a number (its ASCII/Unicode value), e.g. 'a' = 97, 'A' = 65
//       -> use the char itself as the index into an int array of size 256 (all ASCII chars)
// Time: O(n) pre-compute + O(1) per query | Space: O(256) = O(1)
/*class hash{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size :- ");
        int size = sc.nextInt();
        char[]arr=new char[size];
        int[]hash=new int[256];
        System.out.println("Enter Array Characters:-");
        for(int i = 0 ; i < size ; i++){
            arr[i] = sc.next().charAt(0);
            hash[arr[i]]++;          // char -> int index automatically ('a' -> 97)
        }
        System.out.println("Enter The Queries:-");
        int q = sc.nextInt();
        while(q!=0){
            System.out.println("Enter Target Char For Which You Need Frequency :- ");
            char target = sc.next().charAt(0);
            System.out.println(hash[target]);
            q--;
        }

    }
}*/

//Hashing alphabets from 'a'-'z'
// Idea: only lowercase letters -> array of size 26; subtract 'a' to map 'a'->0, 'b'->1, ..., 'z'->25
// e.g. 'c' - 'a' = 99 - 97 = 2
// Only works for lowercase input: 'A' - 'a' = -32 -> ArrayIndexOutOfBoundsException
// Time: O(n) + O(1) per query | Space: O(26) = O(1)
/*class hash{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Size Of The Array :- ");
        int size = sc.nextInt();
        char[]arr = new char[size];
        int[]hash = new int[26];
        System.out.println("Enter The Characters Of the Array :- ");
        for(int i = 0 ; i < arr.length ; i++){
            arr[i] = sc.next().charAt(0);
            hash[arr[i]-'a']++;
        }
        System.out.println("Enter Number Of Queries :- ");
        int q = sc.nextInt();
        while(q!=0){
            System.out.println("Enter Target Char For Which Frequency Needs To Be Found Out:-");
            char target = sc.next().charAt(0);
            System.out.println(hash[target-'a']);
            q--;
        }
        sc.close();

    }
}*/

//Hash Map In Java[10^6 greater Numbers Limitation Solution]
//Frequency Counting Using Hash Map
// Why HashMap: an int array can't handle negative numbers or huge values (e.g. 10^9);
//              a HashMap stores only the numbers that actually appear (key = number, value = count)
// Time: O(1) average per put/get -> O(n) total | Space: O(number of distinct elements)
// (Main class kept FIRST so `java CharHashingAndHashMap.java` finds main())
class hash{
    public static void main(String[] args) {
        HashMap<Integer,Integer>map = new HashMap<>();
        int arr[] = {1,1,2,2,3,3,4,4,5,6 };
        for(int i = 0 ; i < arr.length ; i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i] , map.get(arr[i])+1);   // seen before -> count + 1
            }
            else{
                map.put(arr[i],1);                     // first time -> count = 1
            }
            // Shortcut for the if/else above: map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        System.out.println(map); // {1=2, 2=2, 3=2, 4=2, 5=1, 6=1}

        // Test: Highest occurring element
        Solution sl = new Solution();
        System.out.println(sl.mostFrequentElement(new int[]{1, 2, 2, 3, 3, 3}));    // 3
        System.out.println(sl.mostFrequentElement(new int[]{4, 4, 5, 5, 6}));       // 4 (tie -> smallest)
        System.out.println(sl.mostFrequentElement(new int[]{-1000000000, 7, -1000000000})); // -1000000000 (HashMap handles negatives & huge values)
    }
}

// Problem: Highest Occurring Element in an Array (TUF basic hashing - required)
// Return the element that appears most often; if there's a tie, return the SMALLEST one.
// Steps: 1) sort  2) count frequencies with a HashMap  3) find the max frequency
//        4) first element (in sorted order) with that frequency = smallest one with max frequency
// Time: O(n log n) because of the sort (the 3 loops are O(n))
// Space: O(n) for the HashMap
// Can be O(n) without sorting: while scanning the map, update the answer when
// freq > best, or when freq == best and the key is smaller.
class Solution {
    public int mostFrequentElement(int[] nums) {
    Arrays.sort(nums); // sorted -> the first match in step 4 is the smallest (tie-break)
     HashMap<Integer , Integer>map = new HashMap<>();
     for(int i = 0 ; i < nums.length ; i++){
        if(map.containsKey(nums[i])){
            map.put(nums[i] , map.get(nums[i])+1);
        }
        else{
            map.put(nums[i],1);
        }
     }
     int max = Integer.MIN_VALUE; // highest frequency
     for(int i = 0 ; i < nums.length ; i++){
        max = Math.max(map.get(nums[i]) , max);
     }
     int maxnumber=0;
     for(int i = 0 ; i < nums.length ; i++){
        if(map.get(nums[i]) == max){ // Integer vs int -> Java unboxes, so == compares values safely
            maxnumber = nums[i];
            break;
        }
     }
     return maxnumber;
    }
}
