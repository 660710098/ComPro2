import java.util.Scanner;
    class Node {
        private int info;
        private Node link;
        public Node(int info, Node link){
            this.info=info;
            this.link=link;
        }
        public Node(int info){
            this(info,null);
        }
        public Node(){
            this(0,null);
        }
        public int getInfo(){
            return this.info;
        }
        public Node getLink(){
            return this.link;
        }
        public void setInfo(int info){
            this.info = info;
        }
        public void setLink(Node link){
            this.link = link;
        }
        public String toString(){
            return ""+this.info;
        }
    }
    
public class listNum {
    private Node head=null;
    public listNum(){

    }
    public void addNode(int newInfo){
        Node newNode = new Node(newInfo);
        head = newNode;
    }
    public void addTailNode(int newInfo){
        Node newNode = new Node(newInfo);
        Node t1 = head;
        Node t2 = head;
        while (t1 != null) {
            t2 = t1;
            t1 = t1.getLink();
        }
        if(t1 != t2){
            t2.setLink(newNode);
        }else{
            head.setLink(newNode);
        }
    }
    public void addSort(int newInfo){
        Node newNode = new Node(newInfo);
        Node t1 = head;
        Node t2 = head;
        while (t1 != null && t1.getInfo() < newNode.getInfo()) {
            t2 = t1;
            t1=t1.getLink();
        }
        newNode.setLink(t1);
        if(t1 != t2){
            t2.setLink(newNode);
        }else{
            head = newNode;
        }
    }
    public void DelFirst(){
        if(head != null){
            head = head.getLink();
        }
    }
    public void DelLast(){
        Node t1 = head;
        Node t2 = head;
        while (t1 != null && t1.getLink() != null) {
            t2=t1;
            t1=t1.getLink();
        }
        if(t2 != null){
            t2.setLink(null);
            if(t1==head){
                head = null;
            }
        }
    }
    public int countNode(){
        Node t = head;
        int count = 0;
        while (t != null) {
            if(t != null){
                count++;
                t = t.getLink();
            }
        }
        return count;
    }
    public int Searching(int info){
        Node t = head;
        int count = 1;
        while (t!=null&& t.getInfo() != info) {
            t=t.getLink();
            count++;
        }
        if(t != null){
            return count;
        }else{
            return 0;
        }
    }
    public void delSearch(int info){
        Node t1 = head;
        Node t2 = head;
        Node t3 = head;
        int found = Searching(info);
        for(int i=0; i<found-1;i++){
            t2 = t1;
            t1 = t1.getLink();
        }
        if(t2 != null){
            t2.setLink(null);
            if(t1 == head){
                head = null;
            }else{
                t3.setLink(t1.getLink());
            }
        }
    }
    public String toString(){
        Node trav = head;
        String str ="";
        while (trav!=null) {
            str=str.concat(trav.toString());
            //str=str.concat(""+trav.getInfo());
                trav = trav.getLink();
                if(trav!=null){
                    str=str.concat(" | ");
                }
        }
        return str;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        listNum listNum1 = new listNum();
            listNum1.addNode(10);
            listNum1.addNode(20);
            listNum1.addNode(30);
            System.out.println(listNum1);
            System.out.println("ONE : "+listNum1.countNode());
            listNum1.addTailNode(99);
            System.out.println("TWO :"+listNum1);
            listNum1.addSort(25);
            System.out.println("THREE : "+listNum1);
            listNum1.DelFirst();
            System.out.println("FOUR : "+listNum1);
            listNum1.DelLast();
            System.out.println("FIVE : "+listNum1);
            System.out.println("SIX : ");
            int SearchInfo = sc.nextInt();
            if(listNum1.Searching(SearchInfo) != 0){
                System.out.println("Foun : "+listNum1.Searching(SearchInfo));
            }else{
                System.out.println("Not Found");
            }
            System.out.println(("SEVEN : "));
            int info2 = sc.nextInt();
            listNum1.delSearch(info2);
            System.out.println(listNum1);
    }
}
