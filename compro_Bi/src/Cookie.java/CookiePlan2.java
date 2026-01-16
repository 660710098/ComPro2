import java.util.Scanner;

public class CookiePlan2 {
    static int planCookie(int[] flours, int[] butters){
        int con = 0;
        int[] flour = flours;
        int[] butter = butters;
        for(int i=1;i<flour.length;i++){
            if(flour[i]<60 || butter[i]<30){
                con++;
                System.out.println(i);
            }else {
                continue;
            }
        }
        return con;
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
        int con = planCookie(flours, butters);
        System.out.printf("There are %d days that ingredients are insufficient",con);
    }
}