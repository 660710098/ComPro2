package pig;
import java.util.Scanner;

    class House{
        int width;
        int length;
        int piggies;
        public String name;
        int real;
        //int area = (width*length);
        House(int w, int l) {
            this.width = w;
            this.length = l;
        }
        House(int wid, int length, int pig, String n){
            width = wid;
            this.length = length;
            piggies = pig;
            this.name = n;
            System.out.println(this.name+", Width "+width+", Length "+this.length+", Piggies "+piggies);

        }
        void printPiggies() {
            int use = piggies*9;
            int area = (width*length);
            int left = area - use;
            System.out.println(this.name+", Piggies "+piggies+", Used "+use+", Left "+left);
        }
        static void encourage() {
            System.out.println("Piggy Together STRONG!");
        }
        boolean addPiggies(int k){
            int hp = 9*(piggies+k);
            int area = (width*length);
            if(hp<=area){
                this.piggies += k;
                return true;
            }else{
                return false;
            }
        }
        int removePiggies(int r){
            if(r<piggies){
                piggies -= r;
                real = r;
            }else if(r>=piggies){
                real = piggies;
                piggies = 0;
            }
            return real;
        }
    }
public class PiggyHouse2 {
    public static void main(String[] args) {
        House.encourage();
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
         House[] h = new House[N];
        for (int i = 0; i < N; i++) {
            int w = sc.nextInt();
            int l = sc.nextInt();
            int pig = sc.nextInt();
            String name = sc.next();
            h[i] = new House(w, l, pig, name);
        }
        while (true) {
            int C = sc.nextInt();
            if (C == 0) {
                break;
            }
            if (C == 1) {
                int m = sc.nextInt();
                h[m-1].printPiggies();
            }
            if (C == 2) {
                int m = sc.nextInt();
                int k = sc.nextInt();
                boolean valid = h[m-1].addPiggies(k);
                if(valid){
                    h[m-1].printPiggies();
                }else {
                    System.out.println("Sorry");
                }
            }
            if (C == 3) {
                int m = sc.nextInt();
                int r = sc.nextInt();
                int p = h[m-1].removePiggies(r);
                System.out.println("remove "+p+" from "+h[m-1].name);
            }
            if (C == 4) {
                int m = sc.nextInt();
                int j = sc.nextInt();
                int k = sc.nextInt();
                int p = h[m-1].removePiggies(k);
                boolean valid = h[j-1].addPiggies(p);
                if(valid){
                    System.out.println("move "+p+" piggies from "+h[m-1].name+" to "+h[j-1].name);
                }else {
                    h[m-1].addPiggies(p);
                    System.out.println("Unsuccessful");
                }
            }
        }
    }
}
