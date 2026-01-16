import java.util.Scanner;
    class Ethanol{
        int kem;
        int ethanol;
        int etha;
        Ethanol(int kem, int ethanol){
            this.kem = kem;
            this.ethanol = ethanol;
            this.etha = ethanol;
        }
        public void used(int cha){
            int chai = cha;
            if(chai>this.etha){
                this.etha = 0;
            }else {
                this.etha = etha-chai;
            }
        }
        public void printinfo(){
            System.out.println("Ethanol" + " " + this.kem + "%" + " " + "(" + this.etha + "ml./" + this.ethanol + "ml.)");
        }
    }
public class Ethanol1 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int kem = sc.nextInt();
            int ethanol = sc.nextInt();
            int chai = sc.nextInt();

            Ethanol et = new Ethanol(kem, ethanol);
            et.used(chai);
            et.printinfo();
        }
}
