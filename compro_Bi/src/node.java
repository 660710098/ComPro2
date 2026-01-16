
public class node {
    private Object info;
    private Node link;
    public node(Object info,Node link){
       this.info=info;
       this.link=link;
    }
    public node(Object info){
        this(info,null);
    }
    public node(){
        this(null,null);
    }
    public Object getInfo() {
	    return this.info;
    }
    public Node getLink() {
        return this.link;
    }
    public void setInfo(int info) 
    {
	    this.info=info;
    }
    public void setLink(Node node) {
        this.link = node;
    }
    public String toString() {
	    return ""+this.info;
    }
}