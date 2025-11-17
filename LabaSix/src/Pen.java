class Pen extends Stationery {
    private String inkColor;

    public Pen(String name, double price, String inkColor) {
        super(name, price, StationeryType.PEN);
        this.inkColor = inkColor;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Ink Color: " + inkColor);
    }
}
