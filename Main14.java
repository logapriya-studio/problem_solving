public class Main14 {
    public static void main(String[] args) {
       int z = 5;
++z;
System.out.println(z); // 6
--z;
System.out.println(z); // 5


int x = 5;

++x; // Increment x by 1
System.out.println(x); // 6

--x; // Decrement x by 1
System.out.println(x); // 5


int peopleInRoom = 0;

// 3 people enter
peopleInRoom++;
peopleInRoom++;
peopleInRoom++;

System.out.println(peopleInRoom); // 3

// 1 person leaves
peopleInRoom--;

System.out.println(peopleInRoom); // 2

int x = 10;
x += 5;


int savings = 100; 
savings += 50; // add 50 to savings
System.out.println("Total savings: " + savings);


boolean isLoggedIn = true;
boolean isAdmin = false;

System.out.println("Regular user: " + (isLoggedIn && !isAdmin));
System.out.println("Has access: " + (isLoggedIn || isAdmin));
System.out.println("Not logged in: " + (!isLoggedIn));
    }
    
}
