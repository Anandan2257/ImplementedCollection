package ArrayList;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DynamicList list = new DynamicList();
        while(true) {
            int value;
            System.out.println("1. Add Values");
            System.out.println("2. Display");
            System.out.println("3. Insert");
            System.out.println("4. Delete");
            System.out.println("5. Length");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter a value: ");
                    value = sc.nextInt();
                    list.add(value);
                    break;
                case 2:
                    list.display();
                    break;
                case 3:
                    System.out.print("Enter Position: ");
                    int posInsert = sc.nextInt();
                    System.out.print("Enter Value: ");
                    value = sc.nextInt();
                    list.insert(posInsert, value);
                    break;
                case 4:
                    System.out.print("Enter Value: ");
                    value = sc.nextInt();
                    list.delete(value);
                    break;
                case 5:
                    System.out.println("Length of Array: " +  list.lengthList());
                    break;
                case 6:
                    System.out.println("Thank You...");
                    return;
                default:
                    System.out.println("Wrong Choice Enter correct one...");
            }
        }
    }
}