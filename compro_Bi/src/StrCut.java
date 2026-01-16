import java.util.Scanner;

public class StrCut {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String txt = sc.nextLine();
        char cut = sc.next().charAt(0);
        
        int kut = txt.indexOf(cut);
        int con=0;
        if(kut==-1){
            System.out.println("no target character found");
        }
            boolean pin = false;
            while(kut!=-1){

                String sub = txt.substring(con,kut);
                if(sub.length()>0){
                    System.out.println(sub);
                    pin = true;
                }

                con = kut+1;
                kut = txt.indexOf(cut,con+1);
            }
            String sub = txt.substring(con, txt.length());
            if(sub.length()>0){
                System.out.println(sub);
                pin = true;
            }
            if(!pin){
                System.out.println(" no output");
            }
    }
}
