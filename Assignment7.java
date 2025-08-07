import java.util.Scanner;
				  /* Day-7 Assignment Questions:
1. All the banks operating in India are controlled by the RBI. RBI has set a well defined guideline (e.g. minimum
interest rate, minimum balance allowed, maximum withdrawal limit etc) which all banks must follow. For example,
suppose RBI has set the minimum interest rate applicable to a saving bank account to be 4% annually; however, banks
are free to use the 4% interest rate or to set any rates above it.
Write a program to implement bank functionality in the above scenario. Note: Create few classes namely Customer,
Account, RBI (Base Class) and few derived classes (SBI, ICICI, PNB etc). Assume and implement required member
variables and methods in each class.
Hint:
class Customer
{
//Personal Details ...
// Few functions ...
}
class Account
{
// Account Detail ...
// Few functions ...
}
abstract class RBI
{
Customer c; //hasA relationship
Account a; //hasA relationship
..
public abstract double getInterestRate();
public abstract double getWithdrawalLimit();
}
class SBI extends RBI
{
//Use RBI functionality or define own functionality.
}
class ICICI extends RBI
{
//Use RBI functionality or define own functionality

2. Design a Payment Gateway System using an interface named PaymentMethod with a method pay(double amount).
Implement this interface in different classes like CreditCardPayment, DebitCardPayment, and UPIPayment. Write a
main class where you can accept payment using different methods.
3. Create a Java application to manage employees in a company. Define an abstract class Employee with a method
calculateSalary(). Then create two subclasses FullTimeEmployee and PartTimeEmployee that override calculateSalary()
method based on their working type. Demonstrate runtime polymorphism by calling calculateSalary() on different types
of employees using the Employee reference.
4. Develop a Java application for a Ticket Booking System that allows users to book tickets for different types of
transportation modes such as Bus, Train, and Flight.
 Define a common interface or abstract class Ticket with a method bookTicket() that each transportation mode
must implement differently.
 Create classes BusTicket, TrainTicket, and FlightTicket that extend the abstract class or implement the
interface.
 Demonstrate runtime polymorphism by calling the bookTicket() method using a reference of the base
class/interface.*/


/* 1. All the banks operating in India are controlled by the RBI. RBI has set a well defined guideline (e.g. minimum
interest rate, minimum balance allowed, maximum withdrawal limit etc) which all banks must follow. For example,
suppose RBI has set the minimum interest rate applicable to a saving bank account to be 4% annually; however, banks
are free to use the 4% interest rate or to set any rates above it.
Write a program to implement bank functionality in the above scenario. Note: Create few classes namely Customer,
Account, RBI (Base Class) and few derived classes (SBI, ICICI, PNB etc). Assume and implement required member
variables and methods in each class.
Hint:
class Customer
{
//Personal Details ...
// Few functions ...
}
class Account
{
// Account Detail ...
// Few functions ...
}
abstract class RBI
{
Customer c; //hasA relationship
Account a; //hasA relationship
..
public abstract double getInterestRate();
public abstract double getWithdrawalLimit();
}
class SBI extends RBI
{
//Use RBI functionality or define own functionality.
}
class ICICI extends RBI
{
//Use RBI functionality or define own functionality
*/

class Customer{
	String name;
	int age;
	String aadharNumber;
	
	public Customer(String name,int age,String aadharNumber){
		this.name=name;
		this.age=age;
		this.aadharNumber=aadharNumber;
	}
	public void customerDisplay(){
		System.out.println("Customer Name : " + name);
		System.out.println("Customer Age : " + age);
		System.out.println("Aadhar Number : " + aadharNumber);
	}
}
class Account{
	String accountNumber;
	double balance;
	
	public Account(String accountNumber,double balance){
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	public void accountDisplay(){
		System.out.println("Account Number : " + accountNumber);
		System.out.println("Balance : " + balance);
	}
}
abstract class RBI{
	Customer c;
	Account a;
	
	public RBI(Customer c,Account a){
		this.c=c;
		this.a=a;
	}
   public abstract double getInterestRate();
   public abstract double getWithdrawalLimit();
   public abstract double getMinBalance();
   
   public void bankDisplay(){
	   c.customerDisplay();
	   a.accountDisplay();
	   System.out.println("Interest Rate : " + getInterestRate());
	   System.out.println("Withdrawal Limit : " + getWithdrawalLimit());
	   System.out.println("Required Minimum Balance : " + getMinBalance());
    }
}
class SBI extends RBI{
	public SBI(Customer c,Account a){
		super(c,a);
	}
	public double getInterestRate(){
		return 4.0;
	}
	public double getWithdrawalLimit(){
		return 100000;
	}
	public double getMinBalance(){
		return 2500;
	}
}
class ICICI extends RBI{
	public ICICI(Customer c,Account a){
		super(c,a);
	}
	public double getInterestRate(){
		return 5.0;
	}
	public double getWithdrawalLimit(){
		return 50000;
	}
		public double getMinBalance(){
		return 2000;
	}
}
class PNB extends RBI{
	public PNB(Customer c,Account a){
		super(c,a);
	}
	public double getInterestRate(){
		return 6.0;
	}
	public double getWithdrawalLimit(){
		return 30000;
	}
	public double getMinBalance(){
		return 1000;
	}
}

class BankMain{
	public static void main(String[] args){
		System.out.println("	SBI Bank Details");
		Customer c1= new Customer("Jeya",22,"7397644044");
		Account a1 = new Account("SBIt17388",40000);
		RBI sbi = new SBI(c1,a1);
		sbi.bankDisplay();
		System.out.println("	ICICI Bank Details");
		Customer c2 = new Customer("Shree",18,"9360890038");
		Account a2 = new Account("ICICI90684",95000);
		RBI icici=new ICICI(c2,a2);
		icici.bankDisplay();
		System.out.println("	PNB Bank Details");
		Customer c3 = new Customer("Jsri",28,"9068493608");
		Account a3 = new Account("PNBT173000",85000);
		RBI pnb=new PNB(c3,a3);
		pnb.bankDisplay();
	}
}

/*	  OUTPUT        

        SBI Bank Details
Customer Name : Jeya
Customer Age : 22
Aadhar Number : 7397644044
Account Number : SBIt17388
Balance : 40000.0
Interest Rate : 4.0
Withdrawal Limit : 100000.0
Required Minimum Balance : 2500.0
        ICICI Bank Details
Customer Name : Shree
Customer Age : 18
Aadhar Number : 9360890038
Account Number : ICICI90684
Balance : 95000.0
Interest Rate : 5.0
Withdrawal Limit : 50000.0
Required Minimum Balance : 2000.0
        PNB Bank Details
Customer Name : Jsri
Customer Age : 28
Aadhar Number : 9068493608
Account Number : PNBT173000
Balance : 85000.0
Interest Rate : 6.0
Withdrawal Limit : 30000.0
Required Minimum Balance : 1000.0         */


/* 2. Design a Payment Gateway System using an interface named PaymentMethod with a method pay(double amount).Implement this interface in 
different classes like CreditCardPayment, DebitCardPayment, and UPIPayment. Write a main class where you can accept payment using different 
methods. */

//import java.util.Scanner;
interface PaymentMethod{
	void pay(double amount);
}
class CreditCardPayment implements PaymentMethod{
	public void pay(double amount){
		System.out.println(amount + " Successfully Paided using CreditCardPayment");
	}
}
class DebitCardPayment implements PaymentMethod{
	public void pay(double amount){
		System.out.println(amount + " Successfully Paided using DebitCardPayment");
	}
}
class UPIPayment implements PaymentMethod{
	public void pay(double amount){
		System.out.println(amount + " Successfully Paided using UPIPayment");
	}
}
class PaymentMain{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Amount to Pay : ");
		double amount = sc.nextDouble();
		System.out.println("Select Your Payment Method");
		System.out.println("1.Credit Card");
		System.out.println("2.Debit Card");
		System.out.println("3.UPI");
		int option=sc.nextInt();
		
		PaymentMethod payment = null;
	    switch(option){
			case 1:
			   payment=new CreditCardPayment();
               break;
			case 2:
			   payment=new DebitCardPayment();
               break;
			case 3:
			   payment=new UPIPayment();
			   break;
			default:
			   System.out.println("Please Select a valid Option");
			   break;
		}
		payment.pay(amount);
	}
}

/*  OUTPUT
Enter Amount to Pay :
10000
Select Your Payment Method
1.Credit Card
2.Debit Card
3.UPI
2
10000.0 Successfully Paided using DebitCardPayment.   */

/*3. Create a Java application to manage employees in a company. Define an abstract class Employee with a method calculateSalary(). Then create
two subclasses FullTimeEmployee and PartTimeEmployee that override calculateSalary() method based on their working type. Demonstrate runtime
polymorphism by calling calculateSalary() on different types of employees using the Employee reference.*/


abstract class Employee{
	String employeeName;
	int employeeID;
	public Employee(String employeeName,int employeeID){
		this.employeeName=employeeName;
		this.employeeID=employeeID;
	}
	public abstract double calculateSalary();
	public void displayDetails(){
		System.out.println("Employee ID : " + employeeID);
		System.out.println("Employee Name : " + employeeName);
	}
}
class FullTimeEmployee extends Employee{
	double monthlySalary;
	
	public FullTimeEmployee(String employeeName,int employeeID,double monthlySalary){
		super(employeeName,employeeID);
		this.monthlySalary = monthlySalary;
	}
	public double calculateSalary(){
		return monthlySalary;
	}
}
class PartTimeEmployee extends Employee{
	int workingHours;
	int salaryPerHour;
	
	public PartTimeEmployee(String employeeName,int employeeID,int workingHours,int salaryPerHour){
		super(employeeName,employeeID);
		this.workingHours = workingHours;
	    this.salaryPerHour = salaryPerHour;
	}
	public double calculateSalary(){
		return workingHours * salaryPerHour;
	}
}
class SalaryMain{
	public static void main(String[] args){
		System.out.println("	Full Time Employee Details");
		Employee emp1 = new FullTimeEmployee("Jeya",113,45000);
		emp1.displayDetails();
		System.out.println("Salary : " + emp1.calculateSalary());
		System.out.println("	Part Time Employee Details");
		Employee emp2 = new PartTimeEmployee("Nandhu",123,24,500);
		emp2.displayDetails();
		System.out.println("Salary : " + emp2.calculateSalary());
	}
}

/*      OUTPUT
Full Time Employee Details
Employee ID : 113
Employee Name : Jeya
Salary : 45000.0
        Part Time Employee Details
Employee ID : 123
Employee Name : Nandhu
Salary : 12000.0      */

/* 4. Develop a Java application for a Ticket Booking System that allows users to book tickets for different types of
transportation modes such as Bus, Train, and Flight.
 Define a common interface or abstract class Ticket with a method bookTicket() that each transportation mode
must implement differently.
 Create classes BusTicket, TrainTicket, and FlightTicket that extend the abstract class or implement the
interface.
 Demonstrate runtime polymorphism by calling the bookTicket() method using a reference of the base
class/interface */

abstract class Ticket{
	String destination;
	public Ticket(String destination) {
		this.destination = destination;
	}
	public abstract void bookTicket();
}

class BusTicket extends Ticket {
	public BusTicket(String destination) {
		super(destination);
	}
	public void bookTicket() {
		System.out.println("Which Location do you want to book the ticket for ? " + destination);
		System.out.println("Seat Number: 21A");
	}
}

class TrainTicket extends Ticket {
	public TrainTicket(String destination) {
		super(destination);
	}
	public void bookTicket() {
		System.out.println("Which Location do you want to book the ticket for ? " + destination);
		System.out.println("Seat Number : 67B");
	}
}

class FlightTicket extends Ticket {
	public FlightTicket(String destination) {
		super(destination);
	}

	public void bookTicket() {
		System.out.println("Which Location do you want to book the ticket for ? " + destination);
		System.out.println("Seat Number : 72D");
	}
}

class TicketMain{
	public static void main(String[] args) {
		Ticket t1 = new BusTicket("Vayanadu");
		Ticket t2 = new TrainTicket("Varkala");
		Ticket t3 = new FlightTicket("Munnar");
		System.out.println("	Bus Ticket Booking");
		t1.bookTicket();
		System.out.println("	Train Ticket Booking");
		t2.bookTicket();
		System.out.println("	Flight Ticket Booking");
		t3.bookTicket();
	}
}

/*    OUTPUT
		Bus Ticket Booking
Which Location do you want to book the ticket for ? Vayanadu
Seat Number: 21A
        Train Ticket Booking
Which Location do you want to book the ticket for ? Varkala
Seat Number : 67B
        Flight Ticket Booking
Which Location do you want to book the ticket for ? Munnar
Seat Number : 72D

*/