package PRATICE;
import java.util.*;
public class Main16 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int size=s.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++)
        {
            arr[i]=s.nextInt();
        }
    
        //int[] arr={1,2,3,4,5};
        int[] ans=new int[arr.length+1];
        int val=7;
        int ind=2;
        for(int i=0;i<ans.length;i++){
            if(i<ind){
                ans[i]=arr[i];
                }
            else if(i==ind){
                    ans[i]=val;
                }
            else if(i>ind){
                    ans[i]=arr[i-1];
                }
                
            }
             System.out.println(ans);
           
    }
    
}
