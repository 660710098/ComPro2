import java.util.Scanner;

class dept{
    int people;
    int student;
    int budget;
    int education;
    int survice = 300_000;
    int donation = 100_000;

    public dept(int people, int student){
        this.people = people;
        this.student = student;
        computeIncome(people, student);
    }
    public void computeIncome(int people, int stident){
        this.budget = (people*500_000)+(student*3_000);
        this.education = (student*5_000);
    }
    public void printReport(){
        System.out.printf("ministry budget = %d\n",budget);
        System.out.printf("education fee = %d\n",education);
        System.out.printf("service fee = %d\n",survice);
        System.out.printf("donation = %d\n",donation);
    }
}
public class Department1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int people = sc.nextInt();
        int student = sc.nextInt();
        dept d = new dept(people,student);
        d.printReport();

    }
}
