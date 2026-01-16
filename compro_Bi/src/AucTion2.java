import java.util.Scanner;
import java.util.Arrays;

public class AucTion2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int pd = sc.nextInt();
        int[] prod = new int[pd];
        int[] con =  new int[pd];

        for(int i=0;i<pd;i++){
            int x = sc.nextInt();
            prod[i] = x;
        }

        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<pd;j++){
                int p = sc.nextInt();
                if(p>prod[j] && con[j]<3){
                        prod[j] = p;
                        con[j] = 0;
                }else {
                    con[j] += 1;
                }
            }
            
            for(int j=0;j<pd;j++){
                System.out.print(prod[j] + " ");
            }
            System.out.println();
        }
    }    
}
