import java.util.Scanner;

public class ChaCo2 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] kep = new int[100];
        int con=0;1
        char kom;
        int co;

        for(;;){
            String text = sc.nextLine();
            con++;
            for(int i=0;i<text.length();i++){
                int x = text.charAt(i);
                int y = (int)x;
                kep[y] += 1;
                if(kep[y]==n){
                    co = con-1;
                    kom = (char) y;
                    System.out.println(kom + "\n" + co);
                    System.exit(0);
                }
            }
        }
    }    
}
