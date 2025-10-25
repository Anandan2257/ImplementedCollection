package stack;
import java.util.*;
public class StackDemo {
    Scanner sc = new Scanner(System.in);
    DynamicStack stack = new DynamicStack();

    public StackDemo(){
        int value;
        while(true){
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. First Element");
            System.out.println("6. Size Of Stack");
            System.out.println("7. Exit");

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter a value: ");
                    value = sc.nextInt();
                    stack.push(value);
                    break;
                case 4:
                    stack.display();
                    break;
                case 2:
                    stack.pop();
                    break;
                case 5:
                    stack.firstElement();
                    break;
                case 3:
                    stack.peek();
                    break;
                case 6:
                    System.out.println("Size of Stack: " +  stack.sizeOfStack());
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
