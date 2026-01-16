
import java.util.Random;

public class p8 {
    public static void main(String[] args) {
        Random random = new Random();
        int n = random.nextInt(10,20); //random number to use in loop condition from 10-20
        //original stack
        stack OddSt = new stack();
        stack EvenSt = new stack();
        //new stack
        stack newOdd = new stack();
        stack newEven = new stack();
        

        String line = String.format("--- Random Numbers [%d] ---", n);
        System.out.println(line);
        try {
            //Random number to store in Stack
            for(int i=0;i<n;i++){
                int rand = random.nextInt(0,100); //random number from 0-100
                System.out.print(rand + " ");
                //check the number is odd or even
                if(rand%2 == 0){
                    EvenSt.push(rand);
                }else{
                    OddSt.push(rand);
                }
            } System.out.println();

            //display number in stack and store to the new one(new stack)
            String eLine = String.format("--- Even Stack [%d] ---", EvenSt.getSize());
            String oLine = String.format("--- Odd Stack [%d] ---", OddSt.getSize());
            System.out.println(eLine);
            while(!EvenSt.isEmpty()){
                int toNew = (Integer)EvenSt.pop();
                System.out.print(toNew + " ");
                newEven.push(toNew);
            } System.out.println();
            System.out.println(oLine);
            while(!OddSt.isEmpty()){
                int toNew = (Integer)OddSt.pop();
                System.out.print(toNew + " ");
                newOdd.push(toNew);
            } System.out.println();

            //compare odd and even number(from new stack)
            int eScore = 0;
            int oScore = 0;
            while(!newEven.isEmpty() && !newOdd.isEmpty()){
                int even = (Integer)newEven.pop();
                int odd = (Integer)newOdd.pop();
                if(even > odd){
                    eScore++;
                }
                else if(odd > even){
                    oScore++;
                }
            }
            // System.out.println("Even Score = " + eScore);
            // System.out.println("Odd Score = " + oScore);
            if(eScore > oScore){
                System.out.println("===> Even is the winner!");
            }
            else if(oScore > eScore){
                System.out.println("===> Odd is the winner!");
            }
        } 
        catch (Exception e) {
            System.out.println(e);
        }
    }
}

