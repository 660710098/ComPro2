import java.util.Scanner;

public class Sedi {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int Se = (x/10) % 10;

        System.out.println(Se);
    }
}
