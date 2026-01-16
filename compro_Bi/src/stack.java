
public class stack {
    private int stackSize;
    private Node stackTop;
    public stack(){
        stackTop = null;
    }

    public void initializeStack(){
        stackTop = null;
    }

    public boolean isEmpty(){
        return (stackTop == null);
    }

    public boolean isFull(){
        return false;
    }

    public void push(Object newItem){
        node newNode = new node(newItem);
        newNode.setLink(stackTop);
        stackTop = newNode;
        stackSize++;
    }

    public Object peek() throws Exception{
        if(isEmpty()){
            throw new Exception("StackUnderflow");
        }
        return stackTop.getInfo();
    }

    public Object pop() throws Exception{
        Object itemInfo;
        if(isEmpty()){
            throw new Exception("StackUnderflow");
        }
        itemInfo = stackTop.getInfo();
        stackTop = stackTop.getLink();
        stackSize--;
        return itemInfo;
    }

    public int getSize(){
        return stackSize;
    }
}
