import java.util.Scanner;

public class OpeSel {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();

        if(z==1){
            int ans = x+y;
            System.out.println(ans);
        }else if(z==2){
            int ans = x-y;
            System.out.println(ans);
        }else if(z==3){
            int ans =x*y;
            System.out.println(ans);
        }else if(z==4){
            if(y!=0){
                int ans = x / y;
                System.out.println(ans);
            }else {
                System.out.println("cannot divide by zero");
            }
        }else if(z==5){
            if(y!=0){
                int ans = x%y;
                System.out.println(ans);
            }else {
                System.out.println("cannot divide by zero");
            }
        }
        sc.close();
    }    
}
