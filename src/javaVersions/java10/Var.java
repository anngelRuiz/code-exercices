package javaVersions.java10;

import java.util.ArrayList;
import java.util.List;

public class Var {

    // not here

    private void notes(){
        /* here is ok but remember to initialise them */
        var x = 2;      // int
        var y = 3.2;    // double
        var t = "abc";  // string

        /* type cannot change */
        var d = 4.5; // double
        // d = "sss";

        /* need to be one statement */
        // var x;
        // x = 2;

        /* var cannot be simply initialises to null; cast the null to a type first */
        //var j = null;
        var j = (String) null;

        /*var is a reserved name but not a reserved word */
        var var = 8; // ok

        /* var not allowed in multideclarations */
        //var a=3, b=4;

        /* caveat: lambdas where the parameter tye can be inferred */
        List<String> ls = new ArrayList<>();
        ls.add("a");
        ls.add("a");
        ls.add("b");

        ls.removeIf((var s) -> s.equals("a")); // Predicate, removes every "a"
    }

    /* Cannot use var as parameters on methods or constructors or static/class variables */
    // private void ConstructorMethod(var x)
    // public void m(var x){}
}

/*
VAR - LVTI - Local Variable Type Inference

Variables must be local
Variables Must be initialised on the line where they are declared
Once initialised, type cannot change
you can use it in init blocks like constructors, methods
Cannot use var as parameters on methods or constructors or static/class variables
var cannot be simply initialises to null; cast the null to a type first
var not allowed in multi-variable declarations
var is a reserved name but not a reserved word
var not allowed in multideclarations
caveat: lambdas where the parameter tye can be inferred

*/
