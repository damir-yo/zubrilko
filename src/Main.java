import Stack.Queue;
import Tasks.Task1;
import Tasks.Task2;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String in = scanner.nextLine();
        int result = Task1.evaluate(in);
        System.out.println("result = " + result);

//        Queue q1 = new Queue();
//        Queue q2 = new Queue();
//        q1.enqueue(1);
//        q1.enqueue(2);
//        q1.enqueue(21);
//        q1.enqueue(87);
//        q2.enqueue(1);
//        q2.enqueue(32);
//        q2.enqueue(67);
//
//        Queue merge = Task2.merge(q1, q2);
//        merge.print();

    }
}