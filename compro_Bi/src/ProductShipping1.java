import java.util.Scanner;

    class Product{
        String name;
        int weigth;
        int price;
        Product(String name, int weigth, int price){
            this.name = name;
            this.weigth = weigth;
            this.price = price;
        }
        void printInfo(){
            System.out.println(this.weigth+" grams of "+this.name+" costs "+this.price+" baht.");
        }
    }
public class ProductShipping1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            String name = sc.next();
            int weight = sc.nextInt();
            int price = sc.nextInt();
            Product p = new Product(name,weight,price);
            p.printInfo();
        }
    }
}
