package Collections.List.ArrayList;

public class MyDynamicArray {

    private int[] arr;
    private int size;

    public MyDynamicArray(){
        arr = new int[5];
        size = 0;
    }


    public void add(int data){
        if(size == arr.length){
            System.out.println("Array is full, Increase capacity from "+arr.length +" to "+(arr.length*2));

            int[] newArray = new int[arr.length*2];

            for(int i=0; i<size; i++){
                newArray[i] = arr[i];
            }

            arr = newArray;
        }
        arr[size++] = data;
    }

    void remove(int index){
        if(index<0 && index>size){
            throw new IndexOutOfBoundsException("Index out of bound");
        }
        for(int i=index; i<size; i++){
            arr[i] = arr[i+1];
        }
        size--;

    }

    void clear(){
        size = 0;
    }

    int size(){
        return size;
    }

    int capacity(){
        return arr.length;
    }

    boolean isEmpty(){
        return size == 0;
    }

    void display(){
        System.out.println();
        System.out.println("Display all data....");

        for(int i=0; i<size; i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {

        MyDynamicArray m1 = new MyDynamicArray();

        m1.add(10);
        m1.add(20);
        m1.add(30);
        m1.add(40);
        m1.add(50);
        m1.add(60);

        m1.display();

        m1.size();
        m1.capacity();

        m1.remove(5);

        m1.display();
    }
}
