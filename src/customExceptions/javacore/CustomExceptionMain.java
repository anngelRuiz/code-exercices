package customExceptions.javacore;

import customExceptions.javacore.exceptions.NameCannotBeNullException;

public class CustomExceptionMain {

    public static void main(String[] args){
        try{
            String name = null;
            createUser(name);
        }catch(NameCannotBeNullException ex){
            System.err.println(ex);
        }
    }

    private static void createUser(String name) throws NameCannotBeNullException{
        if(name == null){
            throw new NameCannotBeNullException("Name is null");
        }
    }
}
