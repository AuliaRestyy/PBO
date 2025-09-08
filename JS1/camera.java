public class camera {
    private int resolution;  
    private String lensType;

    public camera(int resolution, String lensType) {
        this.resolution = resolution;
        this.lensType = lensType;
    }

    public void capturePhoto() {
        System.out.println("Capturing photo at " + resolution + "MP with " + lensType + " lens...");
    }

    public void recordVideo() {
        System.out.println("Recording video using " + lensType + " lens at " + resolution + "MP quality...");
    }

    public void showInfo() {
        System.out.println("Camera Resolution: " + resolution + " MP");
        System.out.println("Lens Type: " + lensType);
    }
}
