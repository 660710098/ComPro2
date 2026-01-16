package P9;

import java.util.Random;

public class P9 {
    public static void main(String[] args) {
        Random random = new Random();
        int n = random.nextInt(10,20);

        Queue Even = new Queue();
        Queue Odd = new Queue();

        String line = String.format("--- Random numbers [%d] ---", n);
        System.out.println(line);
        try {
            for(int i=0;i<n;i++){
                int rand = random.nextInt(0,100);
                System.out.print(rand + " ");
                if(rand%2 == 0){
                    Even.enQueue(rand);
                }else{
                    Odd.enQueue(rand);   
                }
            } System.out.println();

            String eLine = String.format("--- Even Stack [%d] ---", Even.getSize());
            String oLine = String.format("--- Odd Stack [%d] ---", Odd.getSize());
            System.out.println(eLine);
            System.out.print("[ ");
            for(int i=0;i<Even.getSize();i++){
                int front = (Integer)Even.front();
                System.out.print(front + " ");
                Even.deQueue();
                Even.enQueue(front);
            } System.out.print("]");
            System.out.println();

            System.out.println(oLine);
            System.out.print("[ ");
            for(int i=0;i<Odd.getSize();i++){
                int front = (Integer)Odd.front();
                System.out.print(front + " ");
                Odd.deQueue();
                Odd.enQueue(front);
            } System.out.print("]");
            System.out.println();

            int eScore = 0;
            int oScore = 0;
            int round = 0;
            while(!Even.isEmpty() && !Odd.isEmpty()){
                int even = (Integer)Even.front();
                int odd = (Integer)Odd.front();

                if(even > odd){
                    eScore++;
                    Even.deQueue();
                    Odd.deQueue();
                    Odd.enQueue(odd);
                } 
                else if(odd > even){
                    oScore++;
                    Odd.deQueue();
                    Even.deQueue();
                    Even.enQueue(even);
                }
                round++;
            }

            if(eScore > oScore){
                System.out.println("===> Winner is Even!");
                System.out.print("Round=" + round +", ");
                String finish = String.format("Win=(E:%d,O:%d), Odd Left=%d", eScore,oScore,Odd.getSize());
                System.out.print(finish);
            }
            else if(oScore > eScore){
                System.out.println("===> Winner is Odd!");
                System.out.print("Round=" + round +", ");
                String finish = String.format("Win=(E:%d,O:%d), Even Left=%d", eScore,oScore,Even.getSize());
                System.out.print(finish);
            }
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
