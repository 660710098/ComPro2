import java.util.Scanner;

public class Re3vans {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a=0, b=0, c=0;

        for(int i=0;i<n;i++){
            int x = sc.nextInt();

            if(a<b && a<c){
                a += x;
                System.out.println("A");
            }else if(b<a && b<c){
                b += x;;
                System.out.println("B");
            }else if(c<a && c<b){
                c += x;
                System.out.println("C");
            }else if(a==b){
                a += x;
                System.out.println("A");
            }else if(a==c){
                a += x;
                System.out.println("A");
            }else if(b==c){
                b += x;
                System.out.println("B");
            }else if(a==b && a==c){
                a += x;
                System.out.println("A");
            }

        }
    }
}
