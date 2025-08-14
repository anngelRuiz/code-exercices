package bestPractices.exceptions;

import java.util.List;

public class AppropiateExceptionSample {

    private static int sumElementFromRangeGood(List<Integer> elements, int startInclusive, int endExclusive){
        if(elements == null){
            throw new NullPointerException("'elements' argument is null");
        }

        if(startInclusive <0 || startInclusive > endExclusive || endExclusive > elements.size()){
            throw new IndexOutOfBoundsException("");
        }
        int sum =0;
        return sum;
    }
}


// Avoid Runtimeexception, Exceptions, throwoable , there are to general