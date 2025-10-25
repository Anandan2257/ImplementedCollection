package Queue;

public class DynamicQueue {
    final static int initialCapacity = 2;
    private int[] arr;
    private int size;
    private int capacity;

    DynamicQueue(){
        arr = new int[initialCapacity];
        size = 0;
        capacity = initialCapacity;
    }

    public void add(int value){
        if(size >= capacity){
            System.out.println("Queue is Full");
        }else{
            arr[size++] = value;
            System.out.println("Added " + value + " successfully..");
        }
    }

    public void offer(int value){
        if(size >= capacity){
            capacity*=2;
            int[] newArr = new int[capacity];
            if (size >= 0) System.arraycopy(arr, 0, newArr, 0, size);
            arr = newArr;
        }
        arr[size++] = value;
    }

    public void remove(){
        if (size <= 0) {
            System.out.println("Queue is empty!");
            return;
        }
        System.out.println("Removed Element is: " + arr[0]);

        for (int i = 0; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;
    }

    public void peek(){
        if(size <= 0){
            System.out.println("Queue is Empty..");
        }else{
            System.out.println("Peeked Element: " + arr[0]);
        }
    }

    public void display(){
        if(size <= 0){
            System.out.println("| Empty |");
        }else{
            System.out.print("| ");
            for(int i = 0; i < size;i++){
                System.out.print(arr[i] + " | ");
            }
            System.out.println();
        }
    }

    public int sizeOfStack(){
        return size;
    }
}
