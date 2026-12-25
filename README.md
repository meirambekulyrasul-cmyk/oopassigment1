Smartphone
Fields: nextID (private static int), id (private final int), available (private boolean), brand (private String), model (private String), price (private double).
Constructor: Smartphone(String brand, String model, double price) assigns a unique auto-incremented id, validates and trims brand and model, validates price, and sets available = true.
Key Methods: getId(), getBrand(), getModel(), getPrice(), isAvailable(), setBrand(String), setModel(String), setPrice(double)
applyDiscount(double percent) - reduces price by percent (must be strictly between 0 and 100).
sell() - sets available to false and returns true; returns false if already unavailable.
restock() - sets available back to true.

Phoneshop
Fields: shopName, location, phones (Smartphone[]), count (int).
Constructor: Phoneshop(String shopName, String location, int capacity) validates non blank names and capacity > 0, allocates phones, and initializes count.
Key Methods: getShopName(), getLocation(), getCount()
addSmartphone(Smartphone phone) - rejects null with IllegalArgumentException; returns false when full (count >= phones.length).
findById(int id) - linear scan returning the matching Smartphone or null.
removeById(int id) - swaps the last active element into the removed slot, clears the trailing reference, decrements count, and returns true (or false if not found).
countAvailable() - counts stored phones where isAvailable() is true.
Main
Creates sample shops and phones, exercises discount, availability, removal behavior, and runs check(String name, boolean ok) assertions plus try and catch blocks for invalid inputs.
