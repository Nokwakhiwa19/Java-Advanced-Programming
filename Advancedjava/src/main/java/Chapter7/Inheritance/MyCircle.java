package Chapter7.Inheritance;

public class MyCircle extends MyShape {
    public MyCircle(int radius) {
        super(radius, 0); // width is unused
    }

    @Override
    public double calcArea() {
        return Math.PI * getLength() * getLength();
    }

    @Override
    public void display(String shape) {
        System.out.println("======== " + shape + " ========");
        System.out.println("Radius: " + getLength());
        System.out.printf("Area: %.2f%n", calcArea());
    }
}
