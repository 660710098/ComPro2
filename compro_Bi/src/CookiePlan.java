import java.util.Scanner;

public class CookiePlan {
    
    static void planCookie(int[] flours, int[] butters,int n){
        int con = 0;
        for(int i=1;i<=n;i++){
            int flour = flours[i];
            int butter = butters[i];
            if(flour<60 || butter<30){
                con++;
                System.out.println(i);
            }else {
                continue;
            }
        }
        System.out.printf("There are %d days that ingredients are insufficient",con);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] flours = new int[n+1];
        int[] butters = new int[n+1];

        for(int i=1;i<=n;i++){
            flours[i] = sc.nextInt();
            butters[i] = sc.nextInt();
        }
        planCookie(flours, butters,n);
    }
}
