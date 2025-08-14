import javax.tools.Diagnostic;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;



public class Test {

    private static volatile Test instance;

    private Test(){}

    public static Test getInstance(){
        if(instance == null){
            synchronized (Test.class){
                if(instance == null){
                    instance = new Test();
                }
            }

        }

        return instance;
    }

}

