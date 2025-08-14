package designpatterns.todelete.proxy;

public class RealImage implements Image{

    private String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
    }

    private void loadFromDisk(String fileName){
        
    }

    @Override
    public void display() {

    }
}
