import java.util.Scanner;

public class ThVoiSU {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int k1=0, k2=0;
        
        for(int i=1;i<=n;i++){
            int sex = sc.nextInt();
            int s1 = sc.nextInt();
            int s2 = sc.nextInt();
            
            if(sex == 1){
                if(s1>8){
                    if(k1<k){
                         k1 = i;
                         k2 = 1;
                    }else if(s2>8){
                        if(k2<k){
                            k1 = i;
                            k2 = 2;
                        }
                    }
                }else if(s2>8){
                    if(k2<k){
                        k1 = i;
                        k2 = 2;
                    }
                }
            }else if(sex == 2){
                if(s2>8){
                    if(k2<k){
                        k1 = i;
                        k2 = 2;
                    }else if(s1>8){
                        if(k1<k){
                            k1 = i;
                            k2 = 1;
                        }
                    }
                }else if(s1>8){
                    if(k1<k){
                        k1 = i;
                        k2 = 1;
                    }
                }   
            }
            System.out.printf("%d %d",k1 ,k2);
            System.out.printf("\n");
        }
    }
}
