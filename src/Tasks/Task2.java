package Tasks;
import Stack.Queue;
import Stack.StackNode;
public class Task2 {
    public static Queue merge(Queue q1, Queue q2){
        Queue result = new Queue();

        while (!q1.isEmpty() && !q2.isEmpty()){
            if (q1.peek() <= q2.peek()){
                result.enqueue(q1.dequeue());
            }else {
                result.enqueue(q2.dequeue());
            }
        }

        while (!q1.isEmpty()){
            result.enqueue(q1.dequeue());
        }

        while (!q2.isEmpty()){
            result.enqueue(q2.dequeue());
        }

        return result;
    }

}
