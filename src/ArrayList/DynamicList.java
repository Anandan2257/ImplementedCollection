package ArrayList;

public class DynamicList {
    final static int initialCapacity = 2;
    private int size;
    private int[] arr;
    private int capacity;

    DynamicList(){
        size = 0;
        arr = new int[initialCapacity];
        capacity = initialCapacity;
    }
    private void increaseSize() {
        if(size >= capacity){
            capacity *= 2;
            int[] newArr = new int[capacity];
            for(int i = 0; i < arr.length;i++){
                newArr[i] = arr[i];
            }
            arr = newArr;
        }
    }
    public void add(int value){
        increaseSize();
        arr[size++] = value;
        System.out.println("Value added");
    }

    public void display(){
        if(size == 0){
            System.out.println("no date consists...");
            return;
        }
        for(int i = 0; i < size;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public void insert(int pos,int value){
        if (pos < 0 || pos > size) {
            System.out.println("Given position is wrong");
            return;
        }
        increaseSize();
        for(int i = size-1;i >= pos;i--){
            arr[i+1] = arr[i];
        }
        arr[pos] = value;
        size++;
        System.out.println("Inserted " + value + " at position " + pos);
    }

    public int lengthList(){
        return size;
    }
    public void delete(int value){
        boolean isFind = false;
        for(int i = 0; i < size;i++) {
            if (arr[i] == value) {
                isFind = true;
                for(int j = i;j < size - 1;j++) {
                    arr[j] = arr[j + 1];
                }
                size--;
            }
        }
        if(!isFind){
            System.out.println("Value not found");
        }

    }
}
