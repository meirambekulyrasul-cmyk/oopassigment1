public class Phoneshop {
    private String shopName;
    private String location;
    private Smartphone[] phones;
    private int count;
    private int capacity;

    public Phoneshop(String shopName, String location, int capacity) {
        if (shopName == null || shopName.trim().isEmpty()) {
            throw new IllegalArgumentException("Shop name cannot be empty");
        }
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Location cannot be empty");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
        this.shopName = shopName.trim();
        this.location = location.trim();
        this.phones = new Smartphone[capacity];
        this.count = 0;
    }

    public String getShopName() {
        return shopName;
    }

    public String getLocation() {
        return location;
    }

    public int getCount() {
        return count;
    }

    public boolean addSmartphone(Smartphone phone) {
        if (phone == null) {
            throw new IllegalArgumentException("Phone cannot be null");
        }
        if (count >= phones.length) {
            return false;
        }
        phones[count] = phone;
        count++;
        return true;
    }

    public Smartphone findById(int id) {
        for (int i = 0; i < count; i++) {
            if (phones[i].getId() == id) {
                return phones[i];
            }
        }
        return null;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (phones[i].getId() == id) {
                phones[i] = phones[count - 1];
                phones[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public int countAvailable() {
        int availableCount = 0;
        for (int i = 0; i < count; i++) {
            if (phones[i].isAvailable()) {
                availableCount++;
            }
        }
        return availableCount;
    }
}