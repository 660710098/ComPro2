package Bus;
import java.util.Scanner;

class Bus{
    String Bname;
    int Cnum;
    int Jseat = 0;
    int Cseat;
    String B = "Active";
        Bus(String name, int num, int seat){
            Bname = name;
            Cnum = num;
            Cseat = seat;
    }
        void reserve(int k){
            
        }
        void printStats(){
            System.out.println(Bname);
            if(Cnum==1){
                System.out.println("Fan");
            }else if(Cnum==2){
                System.out.println("P1");
            }else if(Cnum==3){
                System.out.println("VIP");
            }
            System.out.println(Jseat + " " + Cseat);
            System.out.println(B);
        }
}
public class Bucompa2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
    String id = scan.next();
    int type = scan.nextInt();
    int seats = scan.nextInt();
    Bus b = new Bus(id, type, seats);
    b.printStats();
    }
}
