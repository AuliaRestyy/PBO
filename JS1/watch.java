public class watch {
    private String brand;
    private String color;

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void showInfo() {
        System.out.println("Watch Brand: " + brand);
        System.out.println("Watch Color: " + color);
    }
}
