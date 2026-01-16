
public class nd {
    private Object info;
    private Node link;
    public nd(Object info,Node link){
       this.info=info;
       this.link=link;
    }
    public nd(Object info){
        this(info,null);
    }
    public nd(){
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