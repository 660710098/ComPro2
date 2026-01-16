import java.util.Scanner;

public class Account1 {
    int Account(int money){
        int balance = 10000 + money;
        return balance;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int money = sc.nextInt();
        Account1 acco = new  Account1();
        int sum = acco.Account(money);
        System.out.println(sum);
    }
}
