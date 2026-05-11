import java.util.Arrays;

public class Main17{
    public static void main(String[] args){
        int[] arr={1,2,3,4,5};
        int product=1;
        for(int i=0;i<arr.length;i++){
            product=product*arr[i];
        }
        for(int i=0;i<arr.length;i++){
         product=product/arr[i];
        }
        System.out.print(Arrays.toString(product));
    }
}