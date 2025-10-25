package Queue;

import stack.DynamicStack;

import java.util.Scanner;

public class QueueDemo {
    Scanner sc = new Scanner(System.in);
    DynamicQueue queue = new DynamicQueue();

    public QueueDemo() {
        int value;
        while (true) {
            System.out.println("1. Add");
            System.out.println("2. Offer");
            System.out.println("3. Remove");
            System.out.println("4. Peek");
            System.out.println("5. Display");
            System.out.println("6. Size");
            System.out.println("7. Exit");

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter a value: ");
                    value = sc.nextInt();
                    queue.add(value);
                    break;
                case 2:
                    System.out.print("Enter a value: ");
                    value = sc.nextInt();
                    queue.offer(value);
                    break;
                case 3:
                    queue.remove();
                    break;
                case 4:
                    queue.peek();
                    break;
                case 5:
                    queue.display();
                    break;
                case 6:
                    System.out.println("Size of Queue: " + queue.sizeOfStack());
                    break;
                case 7:
                    System.out.println("Thank You...");
                    System.exit(0);
                default:
                    System.out.println("Wrong Choice Enter correct one...");
            }
        }
    }
}
