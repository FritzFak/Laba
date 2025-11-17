
public class Car implements ICalculate, IVisual {
    private String model;

    public Car(String model) {
        this.model = model;
    }

    @Override
    public int Plus(int a, int b) {
        return a + b;
    }

    @Override
    public int Minus(int a, int b) {
        return a - b;
    }

    @Override
    public void Display() {
        System.out.println("Car model: " + model);
    }
}