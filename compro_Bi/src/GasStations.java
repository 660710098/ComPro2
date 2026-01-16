import java.util.Scanner;

    class GasStation{
        boolean[] Gas;
        int[] numg;
        int[] keep;
        String name;
        GasStation(boolean[] gas, int[] numG){
            Gas = gas;
            numg = numG;
            keep =numG;
        }
        void dispense(int typeG, int getG){
            if(Gas[typeG]){
                if(numg[typeG]==0){
                    System.out.println("No gas available");
                }else if(getG>numg[typeG]){
                    System.out.printf("Dispense %d liters\n",numg[typeG]);
                    numg[typeG] = 0;
                }
                else if(getG<=numg[typeG]){
                    System.out.printf("Dispense %d liters\n",getG);
                    numg[typeG] -= getG;
                }
            }else if(Gas[typeG]==false){
                System.out.println("Invalid gas type");
            }
        }
        void refillStation(int typeG, int fillG){
             if(Gas[typeG]==false){
                System.out.println("Invalid gas type");
            }else if(Gas[typeG]) {
                //System.out.printf("fill=%d",fill);
                if(numg[typeG]==keep[typeG]){
                    System.out.println("No storage capacity available");
                }else if(numg[typeG]<keep[typeG]){
                    int fill = (keep[typeG]-numg[typeG]);
                    if(fillG<=fill){
                        numg[typeG] += fillG;
                        System.out.printf("Refill %d liters\n", fillG);
                    }else{
                        numg[typeG] += fill;
                        System.out.printf("Refill %d liters\n", fill);
                    }
                }/*else if(fillG<=fill){
                    numg[typeG] += fillG;
                    System.out.printf("Refill %d liters\n", fillG);
                }*/
            }
        }
        void report(){
            for(int i=1;i<7;i++){
                if(Gas[i]==true){
                    if(i==1){
                        name = "95S";
                    }else if(i==2){
                        name = "91S";
                    }else if(i==3){
                        name = "E20";
                    }else if(i==4){
                        name = "E85";
                    }else if(i==5){
                        name = "B7";
                    }else if(i==6){
                        name = "B20";
                    }
                    System.out.print(name+" "+numg[i]+",");
                }
            }
            System.out.println();
        }
    }
public class GasStations {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        final int N = scan.nextInt();
        GasStation [] stations = new GasStation[N+1];
        for(int s = 1; s <= N; ++s) {
            boolean[] gas = new boolean[7]; //gas with service
            int[] capa = new int[7]; //capacity for each gas type
        for(int g = 1; g <= 6; ++g) {
            int k = scan.nextInt();
            gas[g] = (k > 0)? true: false;
            capa[g] = k;
        }
        stations[s] = new GasStation(gas, capa);
        }
        
        final int Q = scan.nextInt();
         for(int i = 0; i < Q; ++i) {
            final int A = scan.nextInt();
            final int S = scan.nextInt();
            final int B = scan.nextInt();
            final int C = scan.nextInt();
            GasStation s = stations[S];
            if(A==1){
                s.dispense(B, C);
            }else if(A==2){
                s.refillStation(B, C);
            }else if(A==3){
                s.report();
            }
        }
    }
}
