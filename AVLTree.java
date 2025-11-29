
public class AVLTree<T> {

    private AVLNode<T> root;
    private AVLNode<T> current;

    public enum Order {
        PREORDER,
        INORDER,
        POSTORDER
    }


    public AVLTree() {
        root = null;
        current = null;
    }

    public boolean empty() {
        return root == null;
    }

    public boolean full() {
        return false;
    }

    public T retrieve() {
        return current.data;
    }

    public boolean findkey(int tkey) {
        AVLNode<T> p = root;
        AVLNode<T> q = root;
        if (empty()) 
            return false;

        while (p != null) {
            q = p;
            if (p.key == tkey) {
                current = p;
                return true;
            } else if (tkey < p.key) {
                p = p.left;
            } else 
                p = p.right;
            
        }
        current = q;
        return false;
    }

    //===================Insert===================
    public boolean insert(int k, T val) {
    if (findkey(k)) return false;
    current = null;

    root = insertRec(root, k, val);
    return current != null;
}

 private AVLNode<T> insertRec(AVLNode<T> node, int key, T val) {
        if (node == null) {
            current = new AVLNode<>(key, val);
            return current;
        }

        if (key < node.key) 
        node.left = insertRec(node.left, key, val);
        else if (key > node.key)
         node.right = insertRec(node.right, key, val);
        

        updateBalance(node);
        return balance(node);
    }

      
//===================Delete===================
public boolean removeKey(int k) {
    if (!findkey(k)) return false;
    root = removeRec(root, k);
    current = root;
    return true;
}

private AVLNode<T> removeRec(AVLNode<T> node, int key) {
    if (node == null) return null;

    if (key < node.key) {
        node.left = removeRec(node.left, key);
    } else if (key > node.key) {
        node.right = removeRec(node.right, key);
    } else {
        if (node.left == null) return node.right;
        else if (node.right == null) return node.left;

        AVLNode<T> min = getMin(node.right);
        node.key = min.key;
        node.data = min.data;
        node.right = removeRec(node.right, min.key);
    }

    updateBalance(node);
    return balance(node);
}
//===================Functions===================
    private AVLNode<T> getMin(AVLNode<T> node){
        while (node.left != null)
            node = node.left;
        return node;
    }

    private void updateBalance(AVLNode<T> node) {
    int lh = (node.left != null) ? node.left.height : -1;
    int rh = (node.right != null) ? node.right.height : -1;

    int balanceValue = rh - lh;

    if (balanceValue > 0)
        node.bal = Balance.Plus1;    
    else if (balanceValue < 0)
        node.bal = Balance.Minus1;    
    else
        node.bal = Balance.Zero;      

    node.height = 1 + Math.max(lh, rh);
}

//===================Balance===================
   private int getBalance(AVLNode<T> node) {
    if (node == null) return 0;
    int lh = (node.left != null) ? node.left.height : -1;
    int rh = (node.right != null) ? node.right.height : -1;
    return rh - lh; 
}


private AVLNode<T> balance(AVLNode<T> node) {
    int bf = getBalance(node); 

    
    if (bf < -1) {
        int childBf = getBalance(node.left);
       
        if (childBf > 0) {
            node.left = rotateToLeft(node.left);
        }
        return rotateToRight(node);
    }

    
    if (bf > 1) {
        int childBf = getBalance(node.right);
        
        if (childBf < 0) {
            node.right = rotateToRight(node.right);
        }
        return rotateToLeft(node);
    }

    return node;
}

    //===================Rotation===================
    private AVLNode<T> rotateToLeft(AVLNode<T> rootNode){
        AVLNode<T> childNode = rootNode.right;
        AVLNode<T> subTree = childNode.left;

        childNode.left = rootNode;
        rootNode.right = subTree;

        updateBalance(rootNode);
        updateBalance(childNode);
        return childNode;
    }

    private AVLNode<T> rotateToRight(AVLNode<T> rootNode){
        AVLNode<T> childNode = rootNode.left;
        AVLNode<T> subTree = childNode.right;

        childNode.right = rootNode;
        rootNode.left = subTree;

        updateBalance(rootNode);
        updateBalance(childNode);
        return childNode;
    }

    //===================Update===================
    public boolean update(int tkey, T data) {
        if (!findkey(tkey)) return false;
        current.data = data;
        return true;
    }


//===================Traversal===================
    public void traverse(Order ord) {
        if (root == null) return;
        if (ord == Order.INORDER) inorder(root);
        else if (ord == Order.PREORDER) preorder(root);
        else if (ord == Order.POSTORDER) postorder(root);
    }

    private void inorder(AVLNode<T> node) {
        if (node == null) return;
        inorder(node.left);
        System.out.println(node.key + " : " + node.data);
        inorder(node.right);
    }

    private void preorder(AVLNode<T> node) {
        if (node == null) return;
        System.out.println(node.key + " : " + node.data);
        preorder(node.left);
        preorder(node.right);
    }

    private void postorder(AVLNode<T> node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.println(node.key + " : " + node.data);
    }


public AVLNode<T> getRoot() {
    return root;
}

}
