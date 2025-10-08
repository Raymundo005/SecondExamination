package raymundo_secondexamination;

public class BinaryTree {
    private Node root;
    
    
    public BinaryTree(){
        root = null;
    }
    
    
    public void input(String value){
       root = inputRecord(root, value);
    }
    
    private Node inputRecord(Node root, String value){
        if (root == null){
            return new Node(value);
        }
        
        if(value.compareToIgnoreCase(root.getValue()) < 0)
        {
            root.setLeft(inputRecord(root.getLeft(), value));
        }
        else if (value.compareToIgnoreCase(root.getValue()) > 0){
            root.setRight(inputRecord(root.getRight(), value));
        }
        return root;
    }
    
    public void preOrder(){
        System.out.print("Preorder: ");
        PreRecord(root);
        System.out.println();
    }
    
    private void PreRecord(Node root){
        if(root != null)
        {
            System.out.print(root.getValue() + " ");
            PreRecord(root.getLeft());
            PreRecord(root.getRight());
        }
    }
    
    
    public void inOrder(){
        System.out.print("Inorder: ");
        InRecord(root);
        System.out.println();
    }
    
    private void InRecord(Node root){
        if(root != null)
        {
            InRecord(root.getLeft());
            System.out.print(root.getValue() + " ");
            InRecord(root.getRight());
        }
    }
    
    public void postOrder(){
        System.out.print("Postorder: ");
        PostRecord(root);
        System.out.println();
    }
    
    private void PostRecord(Node root){
        if(root != null)
        {
            PostRecord(root.getLeft());
            PostRecord(root.getRight());
            System.out.print(root.getValue() + " ");
        }
    }
}
