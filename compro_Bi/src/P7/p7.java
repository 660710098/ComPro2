package P7;
import java.util.Scanner;
import java.util.Stack;

class Node{
    private Object info;
    private Node link;
    public Node(Object info,Node link){
        this.info=info;
        this.link=link;
    }
    public Node(Object info){
        this(info,null);
    }
    public Node(){
        this(0,null);
    }
    public Object getInfo(){
        return this.info;
    }
    public Node getLink(){
        return this.link;
    }
    public void setInfo(Object info){
        this.info=info;
    }
    public void setLink(Node node){
        this.link=node;
    }
    public String toString(){
        return ""+this.info;
    }
}
class stack {
    private int stacksize = 0;
    private Node stackTop = null;
    public stack(){
        stackTop = null;
    }
    public boolean isEmptyStack(){
        return(stackTop==null);
    }
    public boolean isFullStack(){
        return false;
    }
    public void push(Object newItem){
        Node newNode = new Node(newItem);
        newNode.setLink(stackTop);
        stackTop=newNode;
        stacksize++;
    }
    public Object pop() throws Exception{
        Object itemInfo;
        if (isEmptyStack()){
            throw new Exception("StackUnderflow");
        }
        itemInfo = stackTop.getInfo();
        stackTop=stackTop.getLink();
        stacksize--;
        return itemInfo;
    }
    public Object peek() throws Exception{
        if(isEmptyStack()){
            throw new Exception("StackUnderflow");
        }
        return stackTop.getInfo();
    }
    public int getSize(){
        return stacksize;
    }
}
public class p7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input Base 10");
        int num = sc.nextInt();
        int n = num;
        stack s = new stack();
        
        try{
            while(num>0){
                int bit = num%2;
                s.push(bit);
                if(s.isFullStack()){
                    System.out.println("error");
                }
                num=num/2;
            }
            System.out.print(String.format("%d Base 10 is ",n));
            while (!(s.isEmptyStack())) {
                System.out.print(s.pop());
            }
            System.out.print(" Base 2");
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
