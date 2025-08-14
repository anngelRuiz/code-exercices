package todelete;

public class MyGenericClass<T> {

    T obj;

    public MyGenericClass(T obj){
        this.obj = obj;
    }

    public void displayObjectDetails(){
        System.out.println("The type of object:" + obj.getClass().getName());
    }

    public T getObject(){
        return obj;
    }

}

//MyGenericClass<String> s = new MyGenericClass<>("angel");
//s.displayObjectDetails();
//System.out.println(s.getObject());