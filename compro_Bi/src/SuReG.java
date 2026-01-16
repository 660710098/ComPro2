import java.util.Scanner;

public class SuReG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int C = sc.nextInt();
        int[][] map = new int[R][C];

        int p = sc.nextInt();
        int q = sc.nextInt();
        int h = sc.nextInt();
        int w = sc.nextInt();
        int start = h+p-1;
        int stop = w+q-1;
        if(p>R || p<=0 || q<=0 || q>C){
            System.out.println("invalid input");
        }else if(start>R || start<=0 || stop<=0 || stop>C){
            System.out.println("invalid input");
        }else {
            for(int i=p-1;i<start;i++){
                for(int j=q-1;j<stop;j++){
                    map[i][j] = 1;
                }
            }
    
            for(int i=0;i<R;i++){
                for(int j=0;j<C;j++){
                    System.out.print(map[i][j] + " ");
                }
                System.out.println();
            }
        }
    }    
}
