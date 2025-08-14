package bestPractices;

public class StringConcatenation {

    public static void main(String[] args){
        System.out.println(" -- BAD PRACTICE --");
        long startTime = System.currentTimeMillis();
        showBadPractice();
        System.out.println("Time spent in ms: " + (System.currentTimeMillis() - startTime));

        System.out.println(" -- GOOD PRACTICE --");
        startTime = System.currentTimeMillis();
        showGoodPractice();
        System.out.println("Time spent in ms: " + (System.currentTimeMillis() - startTime));
    }

    private static void showBadPractice(){
        String numericalSequence = "";
        for(int i=0; i < 10_000; i++){
            numericalSequence += i;
        }
        System.out.println(numericalSequence);
    }

    private static void showGoodPractice(){
        StringBuilder numericalSequence = new StringBuilder();
        for(int i=0; i < 10_000; i++){
            numericalSequence.append(i);
        }
        System.out.println(numericalSequence);
    }
}

/*

Note:
Cannot modify existing strings
so a new string is created

------------------------------------------------
StringBuilder  - default choide
StringBuffer   - thread-safe version
StringJoiner   - convenient version for choosing a separtor between strings

------------------------------------------------
Ok
String output = "My name is " + user.getName();

------------------------------------------------
Wrong
String output = "My name is " + ... + ... + ... ;

String output;
While(...){
    output += "..."
}
*/
