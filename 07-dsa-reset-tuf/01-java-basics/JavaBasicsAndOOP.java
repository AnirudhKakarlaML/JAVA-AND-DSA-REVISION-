// TUF Foundation Sprint - Java language basics + OOP
// Run: java JavaBasicsAndOOP.java  (runs the Abstraction example at the bottom; uncomment any block to try it)

// public class TUF{
//     public static void main(String[] args) {
//         System.err.println("Hi");
//     }
// }

//DATA TYPES
/*class TUF{
    public static void main(String[]args){
        byte x=100;      // 1 byte : -128 to 127                      -> very small numbers, saving memory in big arrays
        short c = 100;   // 2 bytes: -32,768 to 32,767                -> rarely used
        int v=100;       // 4 bytes: about -2.1 x 10^9 to 2.1 x 10^9  -> DEFAULT choice for whole numbers
        long z = 1000;   // 8 bytes: about -9.2 x 10^18 to 9.2 x 10^18 -> when int can overflow (big sums, products, factorials); write 1000L for big literals
        float n = 5.6f;  // 4 bytes: ~6-7 decimal digits of precision  -> needs 'f' at the end; rarely used
        double p = 5.6;  // 8 bytes: ~15-16 decimal digits of precision -> DEFAULT choice for decimals
        char ch = 'A';   // 2 bytes: 0 to 65,535 (Unicode)            -> single character, single quotes
        boolean b = true;// true / false                              -> conditions and flags
        // DSA tip: if a value can go above ~2 x 10^9 (e.g. sum of 10^5 numbers each up to 10^9), use long, not int
    }
}*/

//Operators
/*class TUF{
    public static void main(String[] args){
        // Arithmetic operators - +,-,*,/,%
        //Unary Operators -> +,-,++,--
        int num1 = 6;
        int num2 = -num1;
        boolean fl1 = true;
        boolean fl2 = !fl1;
        //Understanding ++ , --
        //++->Pre Increment And Post Increment Same For --
        int num11 = 6;
        int num21 = num11++; //Post: assign first, then increment -> num21 = 6 , num11 = 7
        int num111=++num11;  //Pre : increment first, then assign -> num11 = 8 , num111 = 8
        //Relational Operators[==,<=,>=,<,>,!=]->Boolean Result
        //Logical Operators->Same As Digital Logic Implementation[true && true = true , true || false = true , !true = false]
 int score = 10; // Simple assignment
        
        score += 5;     // score becomes 15
        score *= 2;     // score becomes 30
        score -= 4;     // score becomes 26
        score /= 2;     // score becomes 13
        score %= 5;     // score becomes 3
        
        System.out.println("Final score: " + score);
        //Terenary Operator
        int x = 7;
        int y = 8;
        int z = x>y?3:4;
        System.out.println(z);

        



    }
}*/

//Strings
/*class TUF{
    public static void main(String[]args){
        String name = "Anirudh";
        //Length
        System.out.println((name.length()));
        //Particular Character
        System.out.println(name.charAt(0));
        //Particular Sequence
        System.out.println(name.substring(0, 3));//Between 0-2 It Gets Printed
        System.out.println(name.substring(0));//The Whole Sequence From 0 Gets Printrd Till Last Index
        String name1 = "Anirudh";
        String name2 = "Kakarla";
        String FinalName = name1+name2;
        System.out.println(FinalName);
        String s = "Hello";

s.concat(" World");     // Strings are IMMUTABLE: concat returns a NEW string, s itself doesn't change

System.out.println(s);  // prints "Hello", not "Hello World"
s = s.concat(" World"); // store the result to actually change it
System.out.println(s);  // prints "Hello World"
    }

}*/

/*import java.util.Scanner;
class TUF{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a1 = sc.nextLine();
        String a2 = sc.nextLine();
        
    }
}*/

//Implicit And Explicit Type CAsting
/*class TUF{
    public static void main(String[] args) {
        int num1 = 1;
        double num2 = num1;//Implicit
        double num3 = 4;
        int num4 = (int)num3;//Explicit

    }
}*/

//Final Keyword
/*class TUF{
    public static void main(String[] args) {
        final int num=10;
    }
}*/

//Arrays
/*class TUF{
    public static void main(String[] args) {
        int arr[] = new int[5];
        arr[0]=1;
        arr[1]=1;
        // SO On
        //2d array->Matrices
        int[][] arr1 = {{1,2},{3,4}};
        //Indexing->Row and col indexing
        System.out.println(arr1[0][1]);
        int rows = arr1.length;
        int cols = arr1[0].length;
        
    }
}*/

//Conditional Statements
/*class TUF{
    public static void main(String[] args) {
        int num = 12;
        if(num>18) System.out.println("Adult");
        else System.out.println("Child/Teen");
    }
}*/

//Largest Among THREE
/*import java.util.Scanner;
class TUF{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();
        // Fixed: compare each number with BOTH others, use >= so equal values still print,
        // and else-if so only one answer prints
        if(num1 >= num2 && num1 >= num3){
            System.out.println(num1);
        }
        else if(num2 >= num1 && num2 >= num3){
            System.out.println(num2);
        }
        else{
            System.out.println(num3);
        }
    }
}*/

//Switch Case
/*import java.util.Scanner;
class TUF{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        switch(choice){
            case 1:
                System.out.println('M');
                break;
            case 2:
                System.out.println('T');
                break;
            default:
                System.out.println("Invalid");
        }
    }

}*/

//LOOPS
/*class TUF{
    public static void main(String[] args) {
        for(int i = 0 ; i < 10 ; i++){
            System.out.println("Anirudh");
        }
        int arr[] = {1,2,3,4,5};
        int sum = 0;
        for(int i = 0 ; i < arr.length ; i++){
            sum = sum + arr[i];
        }
        int i = 0;
        while( i < 50){
            i = i +2;
        }
        //Do while for atleast one executin
        int x = 0;
        do{
            x=x+2;
        }while(x<0);
    }
}*/

//Try-Catch-Finally
/*class TUF{
    public static void main(String[] args) {
        try{
            int num1 = 10;
            int num2 = 0;
            int num3 = num1/num2;
            System.out.println(num3);
        }
        catch(Exception e){
            System.out.println(e);
        }
        finally{
            System.out.println("DONE");
        }
    }
}*/



//==========OOP==========
/*class Test{
    public static void print(){
        System.out.println("HI");
    }
}
class TUF{
    public static void main(String[] args) {
        Test.print();//Functions Can Be Referenced If There Is Static Method
    }
}*/

/*class Test{
    public  void print(){
        System.out.println("HI");
    }
}
class TUF{
    public static void main(String[] args) {
        // Test.print();//Functions Can Be Referenced If There Is Static Method
        //Now We Need AN Instance
        Test t1 = new Test();
        t1.print();
    }
}*/

/*class Test{
    int age;
    public void assignage(int num) {
        age = num;
    }
}
class TUF{
    public static void main(String[] args) {
        Test t1 = new Test();
        t1.assignage(19);
        System.out.println(t1.age);
        Test t2 = new Test();
        t2.assignage(1);
        System.out.println(t2.age);
        //Here The Age Value Doesnt Change t1 is a seperate blue print'age doesnt change as they are completely assigned for different objects

        

    }

}*/


//No Parameter Methods
/*class TUF{
    private static int give(){
        return 10;
    }
    public static void main(String[] args) {
        give();
        

    }

}*/

//Parameterized Methods
/*class Test{
    public int sum(int a , int b){
        return a+b;
    }
}
class TUF{
    public static void main(String[] args) {
        Test t1 = new Test();
        System.out.println(t1.sum(1, 02));
    }
    

}*/

//Constructors
//Default Constructor
/*class BankAccount{
    double balance;
    public BankAccount(){
        balance = 100;
    }
    public void seeBalance(){
        System.out.println(balance);
    }
}
class TUF{
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();
        b1.seeBalance();;
    }
}*/

//Parameterized Constructor
/*class BankAccount{
    double balance;
    String AccountType;
    BankAccount(double balance){
        this.balance = balance;
        AccountType = "SAVINGS";
    }
    BankAccount(double balance , String AccountType){
        this.balance = balance;
        this.AccountType = AccountType;
    }
    public void getAccountType(){
        System.out.println(AccountType);
    }
}
class TUF{
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(1000);
        System.out.println(b1.balance);
        b1.getAccountType();
        BankAccount b2 = new BankAccount(10000,"CURRENT");
        System.out.println(b2.balance);
        b2.getAccountType();

    }
    
}*/

//Encapsulation
/*class BankAccount{
    private double balance;
    public BankAccount(double balance){
        this.balance = balance;
    }
    public void set_balance(double balance){
        this.balance = balance;
    }
    public double getBalance(){
        return balance;
    }
}
class TUF{
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(10);
        b1.set_balance(100.0000);
        System.out.println(b1.getBalance());
    }
}*/

//Inheritance
// Parent class
/*class Vehicle {
    String numberOfVehicle;

    // Parent constructor
    public Vehicle(String numberOfVehicle) {
        this.numberOfVehicle = numberOfVehicle;
    }

    public void honk() {
        System.out.println("Honk!!!!!!!!!!!!");
    }

    public void printNumberOfVehicle() {
        System.out.println(numberOfVehicle);
    }
}

// Child class 1
class Car extends Vehicle {

    public Car(String numberOfCar) {
        super(numberOfCar);
    }
}

// Child class 2
class Bus extends Vehicle {

    public Bus(String numberOfBus) {
        super(numberOfBus);
    }
}

// Main class
class TUF {
    public static void main(String[] args) {

        Car car = new Car("KA01KJ9876");

        car.printNumberOfVehicle();
        car.honk();

        Bus bus = new Bus("KA08JU7643");

        bus.printNumberOfVehicle();
        bus.honk();
    }
}*/


//Polymorphism
// Parent class
/*class Vehicle {
    String numberOfVehicle;

    // Parent constructor
    public Vehicle(String numberOfVehicle) {
        this.numberOfVehicle = numberOfVehicle;
    }

    public void honk() {
        System.out.println("Honk!!!!!!!!!!!!");
    }

    public void printNumberOfVehicle() {
        System.out.println(numberOfVehicle);
    }
}

// Child class 1
class Car extends Vehicle {

    public Car(String numberOfCar) {
        super(numberOfCar);
    }
}

// Child class 2
class Bus extends Vehicle {

    public Bus(String numberOfBus) {
        super(numberOfBus);
    }
    @Override 
    public void honk(){
        System.out.println("Mine Is Different");
    }
}

// Main class
class TUF {
    public static void main(String[] args) {

        Car car = new Car("KA01KJ9876");

        car.printNumberOfVehicle();
        car.honk();

        Bus bus = new Bus("KA08JU7643");

        bus.printNumberOfVehicle();
        bus.honk();
    }
}*/

//Abstraction
// Main class kept FIRST so `java JavaBasicsAndOOP.java` can find main()
class TUF{
    public static void main(String[] args) {
        // BankAccount b = new BankAccount(); -> ERROR: can't create an object of an abstract class
        BankAccount acc = new SavingsAccount(); // parent reference, child object
        acc.addMoney(500);
        acc.withdraw(200);
        System.out.println(acc.show_balance()); // 300.0
        acc.withdraw(1000);                     // not enough balance -> ignored
        System.out.println(acc.show_balance()); // 300.0
    }
}
abstract class BankAccount{
    double amount;
    abstract void addMoney(double amount);
    abstract void withdraw(double amount);
    public void update_balance(double amount){
        this.amount = amount;
    }
    public double  show_balance(){
        return amount;
    }
}
class SavingsAccount extends BankAccount{
    public void addMoney(double amount){
        super.update_balance(super.show_balance()+amount);
    }
    public void withdraw(double amount){
        if(amount <= super.show_balance()){ // <= so you can withdraw the full balance
            super.update_balance(super.show_balance()-amount);
        }
    }
}
