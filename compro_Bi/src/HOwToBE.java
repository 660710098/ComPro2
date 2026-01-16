import java.util.Scanner;

public class HOwToBE {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int con = 0;
        
        for(;;){
            int x = sc.nextInt();
            if(x==0){
                System.out.println(con);
                break;
            }else {
                con++;
            }
        }
    }
}
