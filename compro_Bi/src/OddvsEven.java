import java.util.Scanner;

public class OddvsEven {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int even = 0;
        int odd = 0;
        
        for(int i=0;i<8;i++){
            int x = sc.nextInt();

            if(x%2==0){
                even += x;
            }else {
                odd += x;
            }
        }

        if(even>odd){
            System.out.println("even");
        }else if(even==odd){
            System.out.println("equal");
        }else if(even<odd){
            System.out.println("odd");
        }
        System.out.printf("%d\n%d", even,odd);
        //System.out.println(odd);
    }    
}
