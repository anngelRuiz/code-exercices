package designpatterns.creational.singleton;

public class BillPugh {
    private BillPugh(){}

    private static class BillPughHelper{
        private static final BillPugh INSTANCE = new BillPugh();
    }

    public static BillPugh getInstance(){
        return BillPughHelper.INSTANCE;
    }

}


// private constrcutor
// Create inner class
// Create getInstance method