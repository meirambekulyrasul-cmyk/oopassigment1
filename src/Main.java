public class Main {
    public static void main(String[] args) {
        Phoneshop shop = new Phoneshop("AITU Mobile", "Astana", 3);

        Smartphone p1 = new Smartphone("Apple", "iPhone 16", 1000.0);
        p1.applyDiscount(10);
        System.out.println("p1 price after 10% discount: " + p1.getPrice());
        Smartphone p2 = new Smartphone("Samsung", "Galaxy S24", 800.0);
        System.out.println("p2 available before sell: " + p2.isAvailable());
        System.out.println("Sell p2 (1st try): " + p2.sell());
        System.out.println("p2 available after sell: " + p2.isAvailable());
        System.out.println("Sell p2 (2nd try): " + p2.sell());
        System.out.println("Available phones in shop: " + shop.countAvailable());

        p2.restock();
        System.out.println("p2 available after restock: " + p2.isAvailable());
        Smartphone p3 = new Smartphone("Google", "Pixel 9", 700.0);

        shop.addSmartphone(p1);
        shop.addSmartphone(p2);
        shop.addSmartphone(p3);

        Phoneshop shop1 = new Phoneshop("Mobile shop", "Aktobe", 4);
        Smartphone p4 = new Smartphone("Apple", "iPhone 16", 1000.0);
        Smartphone p5 = new Smartphone("Samsung", "Galaxy S24", 800.0);
        Smartphone p6 = new Smartphone("Google", "Pixel 9", 700.0);
        Smartphone p7 = new Smartphone("Nokia", "3310", 400.0);

        shop1.addSmartphone(p4);
        shop1.addSmartphone(p5);
        shop1.addSmartphone(p6);
        shop1.addSmartphone(p7);
        //Normal
        check("unique IDs", p1.getId() != p2.getId() && p2.getId() != p3.getId());
        check("find by ID works", shop.findById(p3.getId()) == p3);
        check("remove by ID works", shop.removeById(p3.getId()) && shop.getCount() == 2);
        check("sell changes availability to false", p2.sell() && !p2.isAvailable());
        check("cannot sell already sold phone", !p2.sell());
        p2.restock();
        check("restock makes phone available again", p2.isAvailable());
        //Boundary
        Phoneshop emptyShop = new Phoneshop("Empty", "Astana", 1);
        Smartphone p8 = new Smartphone("Xiaomi", "14", 500.0);
        check("remove missing ID is false", !emptyShop.removeById(999));
        check("full shop confirms add", emptyShop.addSmartphone(p8));
        check("discount works", p1.getPrice() == 900.0);


        //Invalid
        try {
            new Smartphone("Sony", "Xperia",  -5.0);
            check("negative price rejected", false);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
            check("negative price rejected", true);
        }
        try {
            new Phoneshop("Bad", "Astana", 0);
            check("zero capacity rejected", false);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
            check("zero capacity rejected", true);
        }
        try {
            new Phoneshop("Bad", "", -1);
            check("have location", false);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
            check("dont have location", true);
        }
        try {
            p1.applyDiscount(100.0);
            check("bad discount rejected", false);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
            check("bad discount rejected", true);
        }
    }

    private static void check(String name, boolean ok) {
        if (ok) {
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name);
        }
    }
}
