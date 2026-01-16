import java.util.Scanner;

public class ChrWatc2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char one = sc.next().charAt(0);
        char two = sc.next().charAt(0);
        char three = sc.next().charAt(0);
        int con1=0,con2=0,con3=0;
       
        int m = sc.nextInt();
        for(int i=0;i<m;i++){
            String txt = sc.next();
            int n = sc.nextInt();
            
            int yw = txt.length();
                for(int j=0;j<n;j++){
                    int ha = sc.nextInt();
                    if(ha<=0){
                        continue;
                    }else if(ha>yw){
                        continue;
                    }else {
                        char dai = txt.charAt(ha-1);
                        if(dai==one){
                            con1++;
                        }else if(dai==two){
                            con2++;
                        }else if(dai==three){
                            con3++;
                        }
                    }
                }
        }
        System.out.println(con1 + "\n" + con2 + "\n" + con3);
    }    
}
