class Stapler extends Stationery {
    private int capacity;

    public Stapler(String name, double price, int capacity) {
        super(name, price, StationeryType.STAPLER);
        this.capacity = capacity;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity);
    }
}