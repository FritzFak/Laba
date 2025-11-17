class Organizer extends Stationery {
    private int numberOfPages;

    public Organizer(String name, double price, int numberOfPages) {
        super(name, price, StationeryType.ORGANIZER);
        this.numberOfPages = numberOfPages;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Pages: " + numberOfPages);
    }
}