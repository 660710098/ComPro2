package ProductShipping2;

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
    }
    class PurchaseOrders{
        int n;
        Product[] product;
        int[] pd;
        int Tprice;
        int Tweigth;
        PurchaseOrders(int n, Product[] product, int[] pd){
            this.product = product;
            this.pd = pd;
            this.n = n;
            for(int i=0;i<n;i++){
                Tprice += this.product[i].price*this.pd[i];
                Tweigth += this.product[i].weigth*this.pd[i];
            }
        }
        void printInfo(){
            System.out.println(this.n+" items = "+this.Tprice+" baht "+this.Tweigth+" grams");
            for(int i=0;i<n;i++){
                System.out.println(this.product[i].name+" "+this.pd[i]+"x"+this.product[i].price+" = "+this.product[i].price*this.pd[i]);
            }
        }
    }
public class ProductShipping2 {
    public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int n = in.nextInt();
            Product[] products = new Product[n];
            int[] amount = new int[n];
            for(int i=0;i<n;i++){
                String name = in.next();
                int weight = in.nextInt();
                int price = in.nextInt();
                products[i] = new Product(name,weight,price);
                amount[i] = in.nextInt();
            }
            PurchaseOrders po = new PurchaseOrders(n,products, amount);
            po.printInfo();
    }
}
