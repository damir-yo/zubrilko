package Stack;

public class Stack {
    private StackNode root;
    private int size;

    public Stack() {
        this.root = null;
        this.size = 0;
    }

    public void push(int value) {
        StackNode newNode = new StackNode(value);
        newNode.setPrevious(root);
        root = newNode;
        size++;
    }

    public Integer pop() {
        if (root == null) {
            return null;
        }

        int result = root.getValue();
        root = root.getPrevious();
        size--;
        return result;
    }

    public Integer peek() {
        if (root == null) {
            return null;
        }
        return root.getValue();
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }
}