
public class AVLNode<T> {
    public int key;
    public T data;
    public Balance bal;
    public AVLNode<T> left, right;
    public int height;  

    public AVLNode(int key, T data) {
        this.key = key;
        this.data = data;
        this.bal = Balance.Zero;
        this.left = this.right = null;
        this.height = 0;
    }
}
