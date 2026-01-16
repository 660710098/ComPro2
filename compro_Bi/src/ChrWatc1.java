import java.util.Scanner;

public class ChrWatc1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char one = sc.next().charAt(0);
        char two = sc.next().charAt(0);
        char three = sc.next().charAt(0);
        String txt = sc.next();

        int n = sc.nextInt();
        int con1=0,con2=0,con3=0,cono=0;
        int yw = txt.length();
        for(int i=0;i<n;i++){
            int ha = sc.nextInt();
            if(ha<=0){
                cono++;
            }else if(ha>yw){
                cono++;
            }else {
                char dai = txt.charAt(ha-1);
            //System.out.println(dai);
                if(dai==one){
                    con1++;
                }else if(dai==two){
                    con2++;
                }else if(dai==three){
                    con3++;
                }
            }
        }
        System.out.println(con1 + "\n" + con2 + "\n" + con3 + "\n" + cono);
    }
}
