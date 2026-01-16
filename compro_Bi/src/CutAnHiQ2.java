import java.util.Scanner;

public class CutAnHiQ2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        char ka = sc.next().charAt(0);
        char[] kep = new char[text.length()];

        int con=0;
        int start=0;
        int stop=0;
        for(int i=0;i<text.length();i++){
            char kom = text.charAt(i);
            kep[i] = kom;
            if(kom==ka){
                con++;
                if(con==1){
                    start = i;
                }else{
                    stop = i;
                }
            }
        }
        int k = (int) ka;
        for(int i=start;i<=stop;i++){
            if(i==start || i==stop){
                System.out.print(kep[i]);
            }else if(kep[i]==ka){
                continue;
            }else{
                System.out.print(kep[i]);
            }
        }
    }    
}
/*method
 -AgeReport
 -ProcessInfo
 -TaskManager
 */