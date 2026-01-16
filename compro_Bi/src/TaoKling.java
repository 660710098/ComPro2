import java.util.Scanner;
    
    class TaoKlingOrder{
        int milk;
        int juice;
        int water;
        int Mtotal;
        String phone;
        String code;
        boolean succeed = false;
        int kub;
        TaoKlingOrder(String phone, int milk, int juice, int water, String code){
            if(milk>0){
                this.milk = milk*10;
                this.Mtotal += this.milk;
            }else {
                this.milk = 0;
            }
            if(juice>0){
                this.juice = juice*20;
                this.Mtotal += this.juice;
            }else {
                this.juice = 0;
            }
            if(water>0){
                this.water = water*15;
                this.Mtotal += this.water;
            }else {
                this.water = 0;
            }
            this.phone = phone;
            this.code = code;
            this.kub = this.phone.indexOf("0");
            if(kub!=0 || phone.length()!=10){
                this.succeed = false;
                this.phone = "0#########";
                System.out.println("invalid phone number");
            }
        }
        public boolean grabOrder(String ph, String co){
                if(ph.equals(this.phone) && co.equals(this.code)){
                    this.succeed = true;
                }else if(kub<0 || this.phone.length()!=10) {
                    this.succeed = false;
                }
            return this.succeed;
        }
        public void printInfo(){
                this.milk = milk/10;
                this.juice = juice/20;
                this.water = water/15;
                if(succeed){
                    System.out.println(this.phone +" "+ this.milk + " "+ this.juice + " "+ this.water + " "+ this.Mtotal + " " + "Y");
                }else {
                    System.out.println(this.phone +" "+ this.milk + " "+ this.juice + " "+ this.water + " "+ this.Mtotal + " " + "N");
                }
        }
    }
public class TaoKling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String phoneNo = sc.next();
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();
        String code = sc.next();
        TaoKlingOrder t = new TaoKlingOrder(phoneNo, n1,n2,n3,code);
        String phone = sc.next();
        String code1 = sc.next();
        boolean flag = t.grabOrder(phone,code1);
        System.out.println(flag);
        t.printInfo(); 

    }
}
