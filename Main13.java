public class Main13{
    public static void main(String[] args) {
        System.out.println(8 + "\n" + 13 + " " + 21 + "\n");
    }
}
int myNum = 15;
myNum = 20;  // myNum is now 20
System.out.println(myNum);

final int myNum = 15;//correct syntax is final int myNum;
myNum = 20;  // will generate an error: cannot assign a value to a final variable

int myNum = 5;
float myFloatNum = 5.99f;
char myLetter = 'D';
boolean myBool = true;
String myText = "Hello";

String name = "John";
System.out.println("Hello " + name);

String firstName = "John ";
String lastName = "Doe";
String fullName = firstName + lastName;
System.out.println(fullName);

int x = 5;
int y = 6;
System.out.println(x + y); // Print the value of x + y

int x = 5;
int y = 6;
int z = 50;
System.out.println(x + y + z);

int x = 5, y = 6, z = 50;
System.out.println(x + y + z);

int x, y, z;
x = y = z = 50;
System.out.println(x + y + z);

// Good
int minutesPerHour = 60;

// OK, but not so easy to understand what m actually is
int m = 60;

final int myNum = 15;
myNum = 20;  // Error: cannot assign a value to final variable 'myNum'

final int MINUTES_PER_HOUR = 60;
final int BIRTHYEAR = 1980;

// Student data
String studentName = "John Doe";
int studentID = 15;
int studentAge = 23;
float studentFee = 75.25f;
char studentGrade = 'B';

// Print variables
System.out.println("Student name: " + studentName);
System.out.println("Student id: " + studentID);
System.out.println("Student age: " + studentAge);
System.out.println("Student fee: " + studentFee);
System.out.println("Student grade: " + studentGrade);

// Create integer variables
int length = 4;
int width = 6;
int area;

// Calculate the area of a rectangle
area = length * width;

// Print variables
System.out.println("Length is: " + length);
System.out.println("Width is: " + width);
System.out.println("Area of the rectangle is: " + area);

char myVar1 = 65, myVar2 = 66, myVar3 = 67;
System.out.println(myVar1);
System.out.println(myVar2);
System.out.println(myVar3);


int items = 50;
float costPerItem = 9.99f;
float totalCost = items * costPerItem;
char currency = '$';

// Print variables
System.out.println("Number of items: " + items);
System.out.println("Cost per item: " + costPerItem + currency);
System.out.println("Total cost = " + totalCost + currency);

var x = 5;  // x is an int
System.out.println(x);

var myNum = 5;         // int
var myDouble = 9.98;   // double
var myChar = 'D';      // char
var myBoolean = true;  // boolean
var myString = "Hello"; // String


var x; // Error
var x = 5;  // OK

var x = 5;  // x is now an int
x = 10;     // OK - still an int
x = 9.99;   // Error - can't assign a double to an int

// Without var
ArrayList<String> cars = new ArrayList<String>();

// With var
var cars = new ArrayList<String>();

