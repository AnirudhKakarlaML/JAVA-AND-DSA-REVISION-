// TUF Foundation Sprint - Day 02: Logic building + Patterns
// Run: java Day02_Patterns.java  (prints every pattern for n = 5; pattern 12 for n = 4)
//
// HOW TO SOLVE ANY PATTERN (TUF method):
//   1. Outer loop = number of ROWS (i)
//   2. Inner loop(s) = what goes in each row -> find a formula in terms of i and n
//      (how many spaces? how many stars/numbers? what value is printed?)
//   3. Print inside the inner loop, then println() after it to go to the next row

class Solution {

    // Pattern 1 - Square of stars
    // *****
    // *****
    // *****
    // *****
    // *****
    // Row i: always n stars
    public void pattern1(int n) {
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= n ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Pattern 2 - Right angled triangle of stars
    // *
    // **
    // ***
    // ****
    // *****
    // Row i: i stars
    public void pattern2(int n) {
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Pattern 3 - Right angled number triangle (column number)
    // 1
    // 12
    // 123
    // 1234
    // 12345
    // Row i: print j = 1..i  -> the COLUMN number is printed
    public void pattern3(int n) {
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= i ; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // Pattern 4 - Right angled number triangle (row number)
    // 1
    // 22
    // 333
    // 4444
    // 55555
    // Row i: print i, i times  -> the ROW number is printed
    public void pattern4(int n) {
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= i ; j++){
                System.out.print(i);
            }
            System.out.println();
        }
    }

    // Pattern 5 - Inverted right angled triangle
    // *****
    // ****
    // ***
    // **
    // *
    // Row i: n - i + 1 stars  (j runs from n down to i -> that's n-i+1 times)
    public void pattern5(int n) {
        for(int i = 1 ; i <= n ; i++){
            for(int j = n ; j >= i ; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Pattern 5 (variant) - Inverted triangle printing j (counting DOWN)
    // 54321
    // 5432
    // 543
    // 54
    // 5
    // Same loop as pattern5, but print j instead of "*"
    public void pattern5Numbers(int n) {
        for(int i = 1 ; i <= n ; i++){
            for(int j = n ; j >= i ; j--){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // Pattern 6 - Inverted numbered right triangle
    // 12345
    // 1234
    // 123
    // 12
    // 1
    // Row i: print 1..(n - i + 1)
    public void pattern6(int n){
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= n-i+1 ; j++ ){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // Pattern 7 - Star pyramid
    //     *
    //    ***
    //   *****
    //  *******
    // *********
    // Row i: (n - i) spaces, then (2i - 1) stars  -> odd numbers 1,3,5,...
    public void pattern7(int n) {
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n-i; j++){
                System.out.print(" ");
            }
            for(int k = 1; k <= 2*i-1; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Pattern 8 - Inverted star pyramid (1-based version)
    // *********
    //  *******
    //   *****
    //    ***
    //     *
    // Row i: (i - 1) spaces, then (2n - 2i + 1) stars
    public void pattern8(int n) {
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i-1; j++){
                System.out.print(" ");
            }
            for(int k = 1; k <= 2*n-2*i+1; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Pattern 8 - same output, 0-based version (i starts at 0)
    // Row i: i spaces, then 2n - (2i + 1) stars
    // Both give the same answer - only the formulas shift by 1 because i starts at 0
    public void pattern8ZeroBased(int n) {
        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < i ; j++){
                System.out.print(" ");
            }
            for(int k = 0 ; k < 2*n-(2*i+1) ; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Pattern 9 - Diamond = pyramid (pattern7) + inverted pyramid (pattern8)
    //     *
    //    ***
    //   *****
    //  *******
    // *********
    // *********
    //  *******
    //   *****
    //    ***
    //     *
    // Reusing methods you already wrote instead of writing the loops again
    public void pattern9(int n) {
        pattern7(n);
        pattern8(n);
    }

    // ---------- Pattern 12 (optional in the plan) - built in 3 steps ----------

    // Step 1 - left half: same as pattern3
    // 1
    // 12
    // 123
    // 1234
    public void pattern12LeftHalf(int n){
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= i ; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // Step 2 - right half: right-aligned, counting DOWN
    //    1
    //   21
    //  321
    // 4321
    // Row i: (n - i) spaces, then i, i-1, ..., 1
    public void pattern12RightHalf(int n){
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= n-i ; j++){
                System.out.print(" ");
            }
            for(int k = i ; k >= 1 ; k--){
                System.out.print(k);
            }
            System.out.println();
        }
    }

    // Step 3 - Pattern 12: Number crown = left half + gap + right half (n = 4)
    // 1      1
    // 12    21
    // 123  321
    // 12344321
    // Row i: 1..i, then (2n - 2i) spaces, then i..1
    // (your version had 8 - 2*i hardcoded for n = 4 -> 2n - 2i works for any n)
    public void pattern12(int n){
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= i ; j++){
                System.out.print(j);
            }
            for(int k = 1 ; k <= 2*n-2*i ; k++){
                System.out.print(" ");
            }
            for(int l = i ; l >= 1 ; l--){
                System.out.print(l);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Solution sl = new Solution();
        int n = 5;
        System.out.println("Pattern 1");           sl.pattern1(n);
        System.out.println("\nPattern 2");         sl.pattern2(n);
        System.out.println("\nPattern 3");         sl.pattern3(n);
        System.out.println("\nPattern 4");         sl.pattern4(n);
        System.out.println("\nPattern 5");         sl.pattern5(n);
        System.out.println("\nPattern 5 (numbers)"); sl.pattern5Numbers(n);
        System.out.println("\nPattern 6");         sl.pattern6(n);
        System.out.println("\nPattern 7");         sl.pattern7(n);
        System.out.println("\nPattern 8");         sl.pattern8(n);
        System.out.println("\nPattern 8 (0-based)"); sl.pattern8ZeroBased(n);
        System.out.println("\nPattern 9");         sl.pattern9(n);
        System.out.println("\nPattern 12 - left half (n = 4)");  sl.pattern12LeftHalf(4);
        System.out.println("\nPattern 12 - right half (n = 4)"); sl.pattern12RightHalf(4);
        System.out.println("\nPattern 12 (n = 4)");               sl.pattern12(4);
    }
}
