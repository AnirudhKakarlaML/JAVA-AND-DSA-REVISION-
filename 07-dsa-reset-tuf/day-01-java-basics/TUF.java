// public class TUF{
//     public static void main(String[] args) {
//         System.err.println("Hi");
//     }
// }

//DATA TYPES
/*class TUF{
    public static void main(String[]args){
        byte x=100;
        short c = 100;
        int v=100;
        long z = 1000;
        float n = 5.6f;
        double p = 5.6;
//Claude must add ranges and when we go that particular data type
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
        int num21 = num1++; //num11 = 7 , num 21 = 6
        int num111=++num11; //num11=7 , num111=7
        //Relational Operators[==,<=,>=,<,>,!=]->Boolean Result
        //Logical Operators->Same As Digital Logic Implementation[True && True = true , True || False = FDalse , !true = false]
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

s.concat(" World");

System.out.println(s);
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
        if(num1 > num2 && num2 > num3){
            System.out.println(num1);
        }
        if(num2 > num1 && num2 > num3){
            System.out.println(num2);
        }
        if(num3 > num1 && num3> num2){
            System.out.println(num1);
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
        if(amount < super.show_balance()){
            super.update_balance(super.show_balance()-amount);
        }
    }
}
