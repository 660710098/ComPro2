import java.util.Scanner;

public class Account2 {
    int balance;
    void Account(int money){
        this.balance = 10000 + money;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int money = sc.nextInt();
        Account2 ans = new Account2();
        ans.Account(money);
        System.out.println(ans.balance);
    }
}
