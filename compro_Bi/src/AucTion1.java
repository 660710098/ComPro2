import java.util.Scanner;
import java.util.Arrays;

public class AucTion1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int pd = sc.nextInt();
        int[] prod = new int[pd];

        for(int i=0;i<pd;i++){
            int x = sc.nextInt();
            prod[i] = x;
        }

        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<pd;j++){
                int p = sc.nextInt();
                if(p>prod[j]){
                    prod[j] = p;
                }
            }
            
            for(int j=0;j<pd;j++){
                System.out.print(prod[j] + " ");
            }
            System.out.println();
        }
    }
}
