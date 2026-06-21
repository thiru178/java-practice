// public static void main(String[] args) {
// 		String name = "Arun";
//         int age = 20;
// 		double salary = 25000.50;
// 		char grade = 'A';
// 		boolean status = true;
// 		System.out.println("Name: " + name);
// 		System.out.println("Age: " + age);
// 		System.out.println("Salary: " + salary);
// 		System.out.println("Grade: " + grade);
// 		System.out.println("Status: " + status);
// 	}
// }
// public class Hello {
//     public static void main(String[] args){
//         int a = 10;
//         int b = 5;
//         System.out.println("Add: " + (a + b));
//  		System.out.println("Sub: " + (a - b));
// 		System.out.println("Mul: " + (a * b));
// 		System.out.println("Div: " + (a / b));
//  	}
//     }
// public class Hello {
//     public static void main(String[] args){
//         System.out.println("Name: Arun");
//         System.out.println("City: Bangalore");
    //     }
// }
// public class Hello {
//     public static void main(String[] args){
//         int a = 10 , b = 5, temp;
//         temp = a;
//         a = b;
//         b = temp;   
//         System.out.println ("a: " + a+ ", b: " + b);
//     }
// }
// public class Hello{
//     public static void main(String[] args) {
//         double radius = 5;
//         double area;
//         area = Math.PI * radius * radius;
//         System.out.println("Area of Circle = " + area);
//     }
// // }
// public class Hello {
//     public static void main(String[] args) {
//         int age = 21;
//         double salary = 50000.50;
//         char grade = 'A';
//         boolean status = true;
//         System.out.println(age);
//         System.out.println(salary);
//         System.out.println(grade);
//         System.out.println(status);
//     }
// }
// 1.arthimatic operation
//  public class Hello {
//     public static void main(String[] args) {
//         int a =10;
//         int b = 5;
//         int c = a + b ;
//         int d = a - b ;
//         int e = a * b ;
//         int f = b / a ;
//         int h = a % b ;
//         System.out.println("Addition: " + c);
//         System.out.println("subraction: " + d);
//         System.out.println("Multiplication: " + e);
//         System.out.println("Division: " + f);
//         System.out.println("Modulus: " + h);
//     }
// }
//  public class Hello {
//     public static void main(String[] args) {
//         int a = 10;
//         int b = 5;
//         System.out.println(a == b);
//         System.out.println(a > b);
//         System.out.println(a < b);
//     }
// }
// public class Hello {
//    public static void main(String[] args) {
//     int a = 20;
//     int b = 5;
//     int c = 4;
//     int d = a - b ;
//     int e = c* d* 365;
//     System.out.println("days: " + e);
//    ;
//    }
// } 
// import java.util.Scanner;
// public class string {
//     public static void main(String[] args)
//      {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter a number: ");
//         int a = sc.nextInt();
//         if (a % 2 == 0) {
//             System.out.println("The given number is even");
//         } else {
//             System.out.println("The given number is odd");
//         }
//     }
// }
//  public class string {
//      public static void main(String[] args)
//       {
//         int a = 10;
//         if(a % 2 == 0){
//             System.out.println("the given number is even");
//         }else{
//             System.out.println("the number is odd");
//         }
//         }
//  }
//  loops
    //   syntax of for loop
    // for(initialization; condition; increment/decrement){
    //     
    // code to be executed
//  for program
// public class Hello {
//     public static void main(String[] args) {
//         for (int i = 0; i <= 10; i++) {
//             System.out.println(i);
//         }
//     }
// }
//  while loop
// public class Hello {
//     public static void main(String[] args) {
//         int i = 0;
//         while (i <= 10) {
//             System.out.println(i);
//             i++;
//         }
//     }
// }
// class Hello {
//     public static void main(String[] args) {
//         int a = 10;
//         int b = 25;
//         int c = 15;
//         if (a > b && a > c)
//             System.out.println("Largest: " + a);
//         else if (b > a && b > c)
//             System.out.println("Largest: " + b);
//         else
//             System.out.println("Largest: " + c);
//     }
// }
// prime number
// class Hello {
//     public static void main(String[] args) {
//        int n = 1000;
//         int sum = 0;
//          for (int i = 1; i <= n; i++) {
//             sum = sum + i;
//         }System.out.println("Sum: " + sum);
//     }
// }
// class Hello {
//     public static void main(String[] args) {
//         int n = 1000;
//         int sum = 0;
//         for (int i = 1; i <= n; i++) {
//             System.out.println(i);  
//             sum = sum + i;          
//         }
//         System.out.println("Total: " + sum); 
//     }
// }
// climbing stairs
// import java.util.Scanner;
// public class Hello {
//     public static int climbStairs(int n) {
//         if (n == 1) return 1;
//         if (n == 2) return 2;
//         int first = 1;   
//         int second = 2;  
//         for (int i = 3; i <= n; i++) {
//             int third = first + second;
//             first = second;
//             second = third;
//         }
//          return second;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//          System.out.print("Enter steps: ");
//         int n = sc.nextInt();
//         System.out.println("Total ways: " + climbStairs(n));
// //     }
// // }
// class Hello {
//     static void countdown(int n) {
//         if(n==0){
//             System.out.println("done!");
//             return;
//         }
//         System.out.println(n);
//         countdown(n-1);
//     }
//     public static void main(String[] args)
//     {
//         int number=5;
//         countdown(number);
//      }
// }
// oops
// Single Inheritance
// class Employee {    
//      void work() { 
//         System.out.println("Employee is working"); 
//     } 
// } 
//  class Developer extends Employee {    
//      void code() { 
//         System.out.println("Developer writes code"); 
//     } 
// } 
//  public class Main { 
//     public static void main(String[] args) { 
//         Developer d = new Developer(); 
//         d.work(); 
//         d.code(); 
//     } 
// } 
//  Multilevel Inheritance
// class Animal {    
//     void eat() { 
//         System.out.println("Animal is eating"); 
//     } 
// } 
//  class Dog extends Animal {    
//      void bark() { 
//         System.out.println("Dog barks"); 
//     } 
// } 
//  class Puppy extends Dog {    
//      void weep() { 
//         System.out.println("Puppy weeps"); 
//     } 
// } 
//  public class Main { 
//     public static void main(String[] args) { 
//         Puppy p = new Puppy(); 
//         p.eat();  
//         p.bark();  
//         p.weep();  
//     } 
// }
//  Hierarchical Inheritance
// class JobRole
// {
//     void assign()
//     {
//         System.out.println("Job role is assigned");
//     }
// }
// class Developer extends JobRole
// {
//     void work()
//     {
//         System.out.println("Developer develops app");
//     }
// }
// class Professor extends JobRole
// {
//     void work()
//     {
//         System.out.println("Professor teaches students");
//     }
// }
    // public class Main { 
//     public static void main(String[] args) { 
        //         Developer d = new Developer(); 
//         d.assign();  
//         d.work();  
//         Professor p = new Professor(); 
//         p.assign();  
//         p.work();  
//     }
// }
// super keyword    
// class Employee {
//     int salary = 25000;
// }
// class Manager extends Employee {
//     int managerSalary = 50000;
//     void display() {
//         System.out.println(super.salary);
//         System.out.println(managerSalary);
//     }
// }
// public class Main {
//     public static void main(String[] args) {
//         Manager m = new Manager();
//         m.display();
//     }
// }
// <method overriding>
// class Animal {
//     void sound() {
//         System.out.println("Animal sound");
//     }
// }
// class Dog extends Animal {
//     @Override
//     void sound() {
//         System.out.println("Dog barks");
//     }
// }
// class AnimalSoundDemo {
//     public static void main(String[] args) {
//         Animal d = new Dog();
//         d.sound();
//     }
// }
// class Shape {    
//  void area() { 
//         System.out.println("Area Calculation"); 
//     } 
// } 
 // class Circle extends Shape {    
//     @Override
//      void area() { 
//         double area = 3.14 * 5 * 5; 
//         System.out.println(area); 
//     } 
// } 
 // class Rectangle extends Shape {     
//     @Override
//     void area() {        
//          int area = 5 * 4;        
//           System.out.println(area); 
//     } 
// } 
 // public class Main { 
//     public static void main(String[] args) { 
//         Shape s; 
 //         s = new Circle();        
//          s.area(); 
 //         s = new Rectangle();        
//          s.area(); 
//     }
// } 
// import java.util.Scanner;
// class Shape {}
// class Rectangle extends Shape {
//     void area(Scanner sc) {
//         System.out.print("Enter length: ");
//         int l = sc.nextInt();
//         System.out.print("Enter breadth: ");
//         int b = sc.nextInt();
//         System.out.println("Rectangle Area = " + (l * b));
//     }
// }
// class Circle extends Shape {
//     void area(Scanner sc) {
//         System.out.print("Enter radius: ");
//         double r = sc.nextDouble();
//         System.out.println("Circle Area = " + (3.14 * r * r));
//     }
// }
// class Square extends Shape {
//     void area(Scanner sc) {
//         System.out.print("Enter side: ");
//         int s = sc.nextInt();
//         System.out.println("Square Area = " + (s * s));
//     }
// }
// public class Main {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("1. Rectangle");
//         System.out.println("2. Circle");
//         System.out.println("3. Square");
//         System.out.print("Enter your choice: ");
//         int choice = sc.nextInt();
//             Rectangle r = new Rectangle();
//             Circle c = new Circle();
//             Square s = new Square();
//             switch (choice) {
//                 case 1 -> r.area(sc);
//                 case 2 -> c.area(sc);
//                 case 3 -> s.area(sc);
//                 default -> System.out.println("Invalid Choice");
//             }
//         }
//     }
// <Interface>
// interface Payment {
//     void draw();
// }
// class UPI implements Payment {
//     @Override
//     public void draw() {
//         System.out.println(" UPI payment");
//     }
// }
// public class Main {
//     public static void main(String[] args) {
//         Payment p = new UPI();
//         p.draw();
//     }
// }
// interface Animal{
//     void sound();
// }
// class Dog implements Animal{
//     @Override
//     public void sound(){
//         System.out.println("Dog Barks");
//     }
// }
// public class Main{
//     public static void main(String[] args) {
//         Dog d= new Dog();
//         d.sound();
//     }
// }
// interface A1{
//     void show();
// }
// interface B{
//     void display();
// }
// class Test implements A1,B{
//     @Override
//     public void show(){
//         System.out.println("Show");
//     }
//     @Override
//     public void display(){
//         System.out.println("Display");
//     }
// }
// public class Main{
//     public static void main(String[] args){
//         Test t = new Test();
//         t.show();
//         t.display();
//     }
// }
// <abstract>
// abstract class Vehicle {
//     abstract void start();
//     void stop() {
//         System.out.println("Vehicle stopped");
//     }
// }
// class Car extends Vehicle {
//     @Override
//     void start() {
//         System.out.println("Car started");
//     }
// }
// public class Main {  public static void main(String[] args) {
//         Vehicle v = new Car();
//         v.start();
//         v.stop();
//     }
// }
// abstract class AbstractShape{
//     abstract double area();
// }
// class Circle extends AbstractShape{
//     @Override
//     double area(){
//         double area = 3.14 * 5 * 5;
//         double diameter = 2 * 5;
//         System.out.println(area);
//         System.out.println(diameter);
//         return area;
//     }
// }
// public class Main {
//     public static void main(String[] args) {
//         AbstractShape shape = new Circle();
//         shape.area();
//     }
// }
// interface Payment {
//     void draw(double amount);
// }
// class UPI implements Payment{
//     @Override
//     public void draw(double amount){
//         System.out.println("Paid$ " + amount + " using UPI");
//     }
// }
// class CreditCard implements Payment{
//     @Override
//     public void draw(double amount){
//         System.out.println("Paid$ " + amount + " using Credit Card");
//     }
// }
// public class Main {
//     public static void main(String[] args) {
//         Payment upiPayment = new UPI();
//         upiPayment.draw(1000.0);
//         Payment creditCardPayment = new CreditCard();
//         creditCardPayment.draw(20000);
//     }
// }
// abstract class Vehicle {
//     abstract void start();
//     void stop() {
//         System.out.println("Vehicle stopped");
//     }
// }
// class car extends Vehicle {
//     @Override
//     void start() {
//         System.out.println("Car started");
//     }
// }
// class bike extends Vehicle {
//     @Override
//     void start() {
//         System.out.println("Bike started");
//     }
// }
// public class Main {
//     public static void main(String[] args) {
//         Vehicle myCar = new car();
//         myCar.start();
//         myCar.stop();
//         Vehicle myBike = new bike();
//         myBike.start();
//         myBike.stop();
//     }
// }
// public class Main {
//     public static void main(String[] args) {
//         int[] arr = {1, 2, 3, 4, 5};
//         java.util.Arrays.sort(arr);
//         int secondlargestnumber = arr[arr.length - 2];
//         System.out.println("Second largest number: " + secondlargestnumber);
//     }
// }
// class Main {
//     public static void main(String[] args) {
//         String word = "madam";
//         String rev = "";
//         for (int i = word.length() - 1; i >= 0; i--) {
//             rev = rev + word.charAt(i);
//         }
//         if (word.equals(rev)) {
//             System.out.println("Palindrome");
//         } else {
//             System.out.println("Not Palindrome");
//         }
//     }
// }
//  public class Main {
//     public static void main(String[] args) {
//         int a=10;
//         int b=0;
//         System.out.println(a/b);
//     }
// }
//  public class Main {
//     public static void main(String[] args) {
//         String s = null;
//         System.out.println(s.length());
//     }
// }
//  public class Main {
//     public static void main(String[] args) {
//         int[] arr = {10,20,30};
//         System.out.println(arr[5]);
//     }
// }
// public class Main {
//     public static void main(String[] args) {
//         s=swiss;
//         for i in s:
//         if s.count(i)==1
//         system.out.println(i);
//         break;
//     }
// }
// public class Main {
//     public static void main(String[] args) {
//         try{
//             int result = 10 / 0;
//             System.out.println(result);
//         }
//         catch(ArithmeticException e){
//             System.out.println("Cannot divide by zero");
//         }
//          System.out.println("Program Continues");
//     }
// }
// public class Main {
//      public static void main(String[] args) {
//          try{
//              int result = 10 / 2;
//          }
//          catch(Exception e){
//                 System.out.println("Exception");
//          }
//          finally{
//                 System.out.println("Finally Executed");
//          }
//         }
//     }
// public class Main {
//     public static void main(String[] args) {
//         int age =16;
//         if(age<18){
//             throw new ArithmeticException("Not Eligible");
//         }
//         System.out.println("Eligible");
//     }
// }
// import java.util.Scanner;
// public class Main {
//     public static void main(String[] args) {
//         try (Scanner sc = new Scanner(System.in)) {
//             System.out.print("Enter age: ");
//             int age = sc.nextInt();
//             try {
//                 if (age < 18) {
//                     throw new ArithmeticException("Age must be 18 or above");
//                 }
//                 System.out.println("Eligible");
//             } catch (ArithmeticException e) {
//                 System.out.println(e.getMessage());
//             }
//         }
//     }
// }
// class InvalidAgeException extends Exception { 
//       InvalidAgeException(String message) { 
//        super(message); 
//     } 
// } 
// public class Main { 
//     static void validate(int age) 
//     throws InvalidAgeException { 
//         if(age < 18) { 
//            throw new InvalidAgeException( 
//             "Not Eligible to Vote"); 
//         } 
//         System.out.println("Eligible"); 
//     } 
 //     public static void main(String[] args) { 
//          try { 
//             validate(20 ); 
//         } 
//     catch(InvalidAgeException e) { 
//          System.out.println(e.getMessage()); 
//         } 
//     } 
// }
//     public static void main(String[] args) { 
//     int[] arr = {10,20,30}; 
//         try { 3.00303
//         System.out.println(arr[5]); 
//         } 
//         catch(ArrayIndexOutOfBoundsException e) { 
//               System.out.println("Invalid Index"); 
//         } 
//     } 
// } 
// public class Main { 
//     public static void main(String[] args) {  \,
//      try { 
//             System.out.println(100 / 0); 
//         } 
//         catch(ArithmeticException e) { 
//             System.out.println("Division by Zero"); 
//         } 
//     } 
// } 
// import java.util.ArrayList;
// public class Main {
//     public static void main(String [] args){
//         ArrayList<Integer> list = new ArrayList<>();
//         list.add(10);
//         list.add(20);
//         list.add(30);
//         // get(index)
//         System.out.println(list.get(1));
//         // remove;
//         System.out.println(list.remove(1));
//         System.out.println(list);
//         // size
//         System.out.println(list.size());
//         // clear()-clear all elements
//     }
// }
// import java.util.ArrayList;
// import java.util.List;
// public class Main {
//     public static void main(String [] args){
//         List<Integer> list = new ArrayList<>();
//         list.add(10);
//         list.add(20);
//         list.add(30);
//         // loop
//         for(int i = 0; i < list.size(); i++) {
//             System.out.println(list.get(i));
//         }
//     }
// }
// import java.util.Arra
// yList;
// public class Main {
//     public static void main(String [] args){
//         ArrayList<String> list = new ArrayList<>();
//         list.add("John");
//         list.add("Jane");
//         list.add("Bob");
//         System.out.println(list);
//         System.out.println("First Student: " + list.get(0));
//         list.remove("Jane");
//         list.set(0, "peter");
//         System.out.println(list);
//         System.out.println("Size: " + list.size());

//         }
//     }
// import java.util.LinkedList;
// public class Main {
//     public static void main(String [] args){
//         LinkedList<String> list = new LinkedList<>();
//         list.add("John");
//         list.add("Jane");
//         list.add("Bob");
//         System.out.println(list);
//         list.addFirst("Alice");
//         list.addLast("Eve");
//         System.out.println(list);
//         String first = list.getFirst();
//         String last = list.getLast();
//         System.out.println("First: " + first + ", Last: " + last);
//         list.removeFirst();
//         System.out.println(list);
//         System.out.println("Size: " + list.size());
//     }
// }

// import java.util.Scanner;
//  public class Main {
//      public static void main(String [] args){
//                 System.out.print("Enter n: ");
//                 try (Scanner sc = new Scanner(System.in)) {
//                     int n = sc.nextInt();
//                     int fact=1;
//                     for(int i=1;i<=n;i++){
//                         fact=fact*i;
//                     }
//                     System.out.println("Factorial: " + fact);
//                 }
//         }
//     }

// import java.util.HashSet;

// public class Main {
//      public static void main(String [] args){
//         HashSet<String> set=new HashSet<>();
//         // add method
//         set.add("CES");
//         set.add("AIDS");
//         set.add("IT");
//         System.out.println(set);
//         // contains
//         System.out.println(set.contains("IT"));
//         System.out.println("size:"+set.size());
//         for(String i : set)
//         {
//             System.out.println(i);
//         }
//      }
//     }
// import java.util.HashSet;
// public class Main {
//      public static void main(String [] args){
//         HashSet<String> set=new HashSet<>();
//         // add method
//         set.add("DHIVYA");
//         set.add("KHAN");
//         set.add("GIRI");
//         System.out.println(set);
//         // contains
//         System.out.println(set.contains("DHIVYA"));
//         System.out.println("size:"+set.size());
//         for(String i : set)
//         {
//             System.out.println(i);
//             set.remove("GIRI");
//             System.out.println(set);
//         }
//      }
// //     }
// import java.util.HashSet;
// class ReverseString {
//     public static void main(String[] args) {
//        HashSet<String> gmail = new HashSet<>();
//        gmail.add("xyz@gmail.com");
//          gmail.add("abc@gmail.com");
//             gmail.add("dhivya@gmail.com");
//             gmail.add("abc@gmail.com");
//             System.out.println(gmail);
//     }
// }
// import java.io.File;
// import java.io.IOException;

// public class Main {
//     public static void main(String[] args) {
//         try {
//             File file = new File("student.txt");
//             file.createNewFile();
//             System.out.println(file.exists());
//             System.out.println(file.getName());
//             System.out.println(file.getAbsolutePath());
//         } catch (IOException e) {
//             System.out.println(e);
//         }
//     }
// }
// import java.io.File;
// import java.io.IOException;
// public class Main {
//     public static void main(String[] args) throws IOException {
//         File file = new File("student.txt");
//         file.createNewFile();
//         System.out.println(file.exists());
//         System.out.println(file.getName());
//         System.out.println(file.getAbsolutePath());
//     }ter = new FileWriter("students.txt")) {
//             writer.write("Hello Java");
//             System.out.println("File written");
//         } catch (IOException e) {
//             System.out.println("Error writing to file");
//         }
//     }
// }
// import java.io.File;
// import java.io.FileReader;
// import java.io.IOException;

// public class Main {
//     public static void main(String[] args) throws IOException {
//         File file = new File("student.txt");
//         file.createNewFile();

//         try (FileReader reader = new FileReader(file)) {
//             int ch;
//             while ((ch = reader.read()) != -1) {
//                 System.out.print((char) ch);
//             }
//         }
//     }
// }
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        File file = new File("student.txt");
        file.createNewFile();
        System.out.println(file.exists());
        System.out.println(file.getName());
        System.out.println(file.getAbsolutePath());
        try (FileWriter writer = new FileWriter("students.txt")) {
            writer.write("click campus bengaluru");
            System.out.println("File written");
        }
    }
}

 






        




      

            






    
    
