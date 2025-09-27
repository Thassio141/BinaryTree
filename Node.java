public class Node {

    public Integer value;

    public Node leftNode;

    public Node rightNode;
    
    public Integer getValue(){
        return value;
    }

    public void setValue(Integer value){
        this.value = value;
    }

    public Node(){}

    public Node(Integer value){
        this.value = value;
    }
}
