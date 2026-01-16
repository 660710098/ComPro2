import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String phone = sc.next();
        int kep = 0;
        int kub = phone.indexOf("0");
        //System.out.println(kep);
        System.out.println(kub);
    }
}
