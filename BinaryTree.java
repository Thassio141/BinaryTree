import java.util.List;

class BinaryTree{

    public Node root;
    
    public BinaryTree(){}

    public Node getRoot(){
        return root;
    }

    public BinaryTree(Node root){
        this.root = root;
    }

    public void insertRec(List<Integer> values){
        this.root = new Node(values.get(0));
        for(int i = 1; i < values.size(); i++){
           findEmptyNode(values.get(i), root);
        }
    }

    public void findEmptyNode(Integer num , Node node){
        if(num > node.value ){
            if(node.rightNode != null){
                findEmptyNode(num ,node.rightNode);
            } 
            else {
                node.rightNode = new Node(num);
            }
        } else{
            if(node.leftNode != null){
                findEmptyNode(num ,node.leftNode);
            }
            else{
                node.leftNode = new Node(num);
            }
        }
    }
}