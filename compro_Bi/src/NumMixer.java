import java.util.Scanner;
import java.util.Arrays;

public class NumMixer {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];

        for(int i=0;i<a.length;i++){
            a[i] = sc.nextInt();
        }

        for(int i=0;i<b.length;i++){
            b[i] = sc.nextInt();
        }

        int k = sc.nextInt();
        boolean tof = (k>0);
        for(int i=0;i<a.length;i++){
            int ku = a[i];
            int ke = b[a.length-1-i];

            if(tof){
                System.out.print(ku + " " + ke + " ");
            }else {
                System.out.print(ke + " " + ku + " ");
            }
        }
        System.out.println();
    }
}
