package basics.generics;

class Box<T>{

    private T item;

    public void add(T item){
        this.item = item;
    }

    public T get(){
        return item;
    }
}

public class GenerixTest {

    public static void main(String[] args) {
        Box<Integer> intergerBox = new Box<>();
        intergerBox.add(20);
        System.out.println("Integer value: " + intergerBox.get());

        Box<String> stringBOx = new Box<>();
        stringBOx.add("Hello");
        System.out.println("Stirng vlaue: " + stringBOx.get());
    }
}


/*
1. Generic Classes
2. Generic Methods
*/
