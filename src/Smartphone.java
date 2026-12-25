public class Smartphone {
    private static int nextID = 1;
    private final int id;
    private boolean available;
    private String brand;
    private String model;
    private double price;

    public Smartphone(String brand, String model, double price) {
        this.id = nextID;
        nextID++;

        setBrand(brand);
        setModel(model);
        setPrice(price);
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Brand cannot be empty");
        }
        this.brand = brand.trim();
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Model cannot be empty");
        }
        this.model = model.trim();
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0");
        }
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }
    public void applyDiscount(double percent) {
        if (percent <= 0 || percent >= 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        double discount = price * percent / 100.0;
        price = price - discount;
    }

    public boolean sell() {
        if (!available) {
            return false;
        }
        available = false;
        return true;
    }
    public void restock() {
        available = true;
    }

}

