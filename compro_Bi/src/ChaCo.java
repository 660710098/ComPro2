import java.util.Scanner;

public class ChaCo {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] kep = new int[100];
        String text = sc.nextLine();
        
        for(int i=0;i<text.length();i++){
            char c = text.charAt(i);
            int k = (int) c;
            kep[k]++;
        }

        for(int i=65;i<=90;i++){
            if(kep[i]>0){
                char a = (char) i;
                System.out.print(a + " " + kep[i]);
                System.out.println();

            }
        }
    }
}
