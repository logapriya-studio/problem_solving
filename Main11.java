import java.util.Scanner;

public class Main11 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        double amount=s.nextDouble();
        double tax;
        if(amount<250000){
            System.out.println("no tax");
        }
        else if(amount>=250000&&amount<=500000){
            tax=amount*0.05;
            System.out.println(tax);
        }
        else if(amount>500000&&amount<1000000){
            tax=amount*0.2;
            System.out.println(tax);
        }
        else if(amount<1000000){
           tax=amount*0.3;
           System.out.println(tax);
        }
    }
    
}
