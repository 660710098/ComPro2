import java.util.Scanner;

public class CutAnHiTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        String cut = sc.next();
        int Front = input.indexOf(cut);
        int Back = input.lastIndexOf(cut);
        String newString = input.substring(Front, Back+1);
        int length = newString.length();

        System.out.print(newString.charAt(0));
        for(int i=1;i<length-1;i++){
            char c = newString.charAt(i);
            char cutC = cut.charAt(0);
            if(c!=cutC){
                System.out.print(c);
            }
        }
        System.out.print(newString.charAt(length-1));
    }
}
