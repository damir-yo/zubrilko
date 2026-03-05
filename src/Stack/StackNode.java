package Stack;

public class StackNode {
    private StackNode previous;
    private final int value;

    public StackNode(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public StackNode getPrevious() {
        return previous;
    }

    public void setPrevious(StackNode previous) {
        this.previous = previous;
    }
}