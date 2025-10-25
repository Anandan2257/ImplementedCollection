package stack;

public class DynamicStack {
    final static int initialCapacity = 2;
    private int[] arr;
    private int size;
    private int capacity;

    DynamicStack(){
        arr = new int[initialCapacity];
        size = 0;
        capacity = initialCapacity;
    }

    public void push(int value){
        if(size >= capacity){
            capacity*=2;
            int[] newArr = new int[capacity];
            for(int i = 0; i < size;i++) {
                newArr[i] = arr[i];
            }
            arr = newArr;
        }
        arr[size++] = value;
        System.out.println("Pushed " + value + " successfully..");
    }

    public void display(){
        if(size == 0){
            System.out.println("........");
            System.out.println(" Empty ");
            System.out.println("........");
        }else {
            System.out.println("........");
            for (int i = size - 1; i >= 0; i--) {
                if(i > 0){
                    System.out.println("   " + arr[i]);
                    System.out.println("........");
                }else{
                    System.out.println("   " + arr[i]);
                }
            }
            System.out.println("........");
        }
    }

    public void pop(){
        if(size > 0){
            int value = arr[--size];
            System.out.println("Popped Element: " + value);
            arr[size] = 0;
        }else{
            System.out.println("Stack is Empty..");
        }
    }

    public void firstElement(){
        if(size <= 0){
            System.out.println("Stack is Empty..");
        }else{
            System.out.println("First Element in Stack: " + arr[0]);
        }
    }

    public void peek(){
        if(size <= 0){
            System.out.println("Stack is Empty..");
        }else{
            System.out.println("Top Element: " + arr[size-1]);
        }
    }

    public int sizeOfStack(){
        return size;
    }
}
