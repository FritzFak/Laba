class Stationery {
    private String name;
    private double price;
    private StationeryType type;

    public Stationery(String name, double price, StationeryType type) {
        this.name = name;
        this.price = price;
        this.type = type;
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public StationeryType getType() {
        return type;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Price: " + price + ", Type: " + type);
    }
}
