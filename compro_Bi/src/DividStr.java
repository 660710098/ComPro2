import java.util.Scanner;

public class DividStr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String txt = sc.next();
        char[] kep = new char[50_000];
        char[] Kep = new char[50_000];
        char[] k = new char[50_000];

        int con=0,Con=0,c=0;
        for(int i=0;i<txt.length();i++){
            char x = txt.charAt(i);
            if(x>='A' && x<='Z'){
                Kep[Con] = x;
                Con++;
            }else if(x>='a' && x<='z'){
                kep[con] = x;
                con++;
            }else{
                k[c] = x;
                c++;
            }
        }

        for(int i=0;i<con;i++){
            System.out.print(kep[i]);
        }
        System.out.println();

        for(int i=0;i<Con;i++){
            System.out.print(Kep[i]);
        }
        System.out.println();

        for(int i=0;i<c;i++){
            System.out.print(k[i]);
        }
        System.out.println();
    }
}
