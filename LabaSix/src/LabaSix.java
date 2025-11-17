public class LabaSix {
    public static void main(String[] args) {
        Stationery[] stationeryItems = new Stationery[3];

        stationeryItems[0] = new Pen("Blue Pen", 1.5, "Blue");
        stationeryItems[1] = new Organizer("Daily Organizer", 5.0, 200);
        stationeryItems[2] = new Stapler("Heavy Duty Stapler", 10.0, 100);

        for (Stationery item : stationeryItems) {
            item.displayInfo();
            System.out.println();
        }
    }
}