public class headphone {
    private String brand;
    private boolean isWireless;

    public headphone(String brand, boolean isWireless) {
        this.brand = brand;
        this.isWireless = isWireless;
    }

    public void playMusic() {
        System.out.println(brand + " headphone is playing music...");
    }

    public void stopMusic() {
        System.out.println(brand + " headphone has stopped the music.");
    }

    public void showInfo() {
        System.out.println("Headphone Brand: " + brand);
        System.out.println("Wireless: " + isWireless);
    }
}
