package Chapter7.Inheritance;

public class MyParallelogram extends MyShape {
    public MyParallelogram(int base, int height) {
        super(base, height);
    }

    @Override
    public double calcArea() {
        return getLength() * getWidth();
    }
}
