package designpatterns.structural.proxy;

public class RealImage implements Image{
    private String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk(fileName); // Load image from disk
    }

    private void loadFromDisk(String fileName) {
        System.out.println("Loading " + fileName);
        // Simulate loading
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void display() {
        System.out.println("Displaying " + fileName);
    }
}
