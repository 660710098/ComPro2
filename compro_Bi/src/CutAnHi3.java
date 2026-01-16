import java.util.Scanner;

public class CutAnHi3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        char bab = sc.next().charAt(0);

        int start = text.indexOf(bab);
        int stop = text.lastIndexOf(bab);
        String text2 = text.substring(start, stop+1);
        
        for(int i=0;i<text2.length();i++){
            char pin = text2.charAt(i);
            if(i==0 || i==text2.length()-1){
                System.out.print(pin);
            }else if(pin==bab){
                continue;
            }else {
                System.out.print(pin);
            }
        }
        }  
}
