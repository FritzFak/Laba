
public class Human implements ICalculate, IVisual {
    private String name;

    public Human(String name) {
        this.name = name;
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
        System.out.println("Human name: " + name);
    }
}