import java.util.Scanner;

public class CutAndHide2 {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String txt = sc.nextLine();
    
    for(;;){
        int num = sc.nextInt();
        //String cut = sc.next();

        if(num==0){
            break;
        }else if(num==1){
            String cut = sc.next();
            int cut1 = txt.indexOf(cut);
            if(cut1>=0){
                String txt1 = txt.substring(cut1);
                txt = txt1;
                System.out.println(txt);
            }else {
                System.out.println(txt);
            }
        }else if(num==2){
            String cut = sc.next();
            int cut2 = txt.lastIndexOf(cut);
            if(cut2>=0){
                String txt1 = txt.substring(0,cut2+cut.length());
                txt = txt1;
                System.out.println(txt);
            }else {
                System.out.println(txt);
            }
        }else if(num==3){
            String cut = sc.next();
            int cut3 = txt.indexOf(cut);
            int cut4 = txt.lastIndexOf(cut);
            if(cut3>=0 && cut4>=0){
                String txt3 = txt.substring(cut3,cut4+cut.length());
                txt = txt3;
                System.out.println(txt);
            }else {
                System.out.println(txt);
            }
        }
    }
   }
}
