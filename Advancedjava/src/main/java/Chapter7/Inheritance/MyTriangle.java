package Chapter7.Inheritance;

public class MyTriangle extends MyShape {
    public MyTriangle(int base, int height) {
        super(base, height);
    }

    @Override
    public double calcArea() {
        return 0.5 * getLength() * getWidth();
    }
}
