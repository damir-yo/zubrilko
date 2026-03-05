package Stack;

public class Queue {
    private StackNode head;
    private StackNode tail;
    private int size;

    public void enqueue(int value){
        StackNode newNode = new StackNode(value);

        if (isEmpty()){
            head = newNode;
            tail = newNode;
        }else {
            tail.setPrevious(newNode);
            tail = newNode;
        }

        size++;
    }

    public int dequeue(){
        if (isEmpty()){
            throw new IllegalStateException("Queue is empty");
        }

        int value = head.getValue();
        head = head.getPrevious();
        size--;

        if (head == null){
            tail = null;
        }

        return value;
    }

    public int peek(){
        if (isEmpty()){
            throw new IllegalStateException("Queue is empty");
        }

        return head.getValue();
    }

    public void print(){
        StackNode current = head;
        while (current != null){
            System.out.println(current.getValue() + " ");
            current = current.getPrevious();
        }

        System.out.println();
    }

    public int getSize(){
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }
}
