import java.util.Scanner;

import pig.House;
class House {
    public int wide;
    public int length;
    public int K=0;
    House(int wide, int length){
        this.wide = wide;
        this.length = length;
    }
    public void printPiggies(){
        System.out.printf("Piggies %d, Space %d\n",K,(K*9));
    }
    static void encourage(){
        System.out.println("Piggy Together STRONG!");
    }
}
public class PiggyHouse1 {
    public static void main(String[] args) {
        House.encourage();
        Scanner sc = new Scanner(System.in);
        int w = sc.nextInt();
        int l = sc.nextInt();
        House Hm = new House(w, l);

        int home = w*l;
        int mu = 0;
         while(true){
            int K = sc.nextInt();
            Hm.K += K;
            int u = 9*(K+mu);
            if(u<=home){
                mu += K;
                Hm.printPiggies();
            }
            else{
                System.out.println("no space, need a new house");
                break;
            }
        }
     }
}