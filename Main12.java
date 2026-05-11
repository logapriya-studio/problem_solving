import java.util.Scanner;

public class Main12 {
    public static void main(String[] args) {
       // int day=(1.monday,2.tuesday,3.wednesday,4.thursday,5.friday,6.saturday,7.sunday);
       Scanner s=new Scanner(System.in);
       int day=s.nextInt();
        switch(day){
            case 1:
            System.out.println("SUNDAY");
            break;
            case 2:
            System.out.println("MONDAY");
            break;
            case 3:
            System.out.println("TUESDAY");
            break;
            case 4:
            System.out.println("wednesday");
            break;
            case 5:
            System.out.println("ThursDAY");
            break;
            case 6:
            System.out.println("FRIDAY");
            break;
            case 7:
            System.out.println("SATURDAY");
            break;
            default:
            System.out.println("no days");
            
        }
    }
    
}
