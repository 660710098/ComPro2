import java.util.Scanner;

public class Account3 {
    int balance;
    void Account(int money){
        this.balance = 10000 + money;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int money = sc.nextInt();
            if(money<=0){
                System.out.println("Error");
            }else {
                Account3 ans = new Account3();
                ans.Account(money);
                System.out.println(ans.balance);
            }
    }
}