package Chapter7.Interfaces;

public class MyRectangle implements IShape, IGraphics{
    @Override
    public void applyPaint(String color) {

    }

    @Override
    public void draw() {

    }

    /**
     * Apply paint on the shape
     *
     * @return
     * @params color The color of the paint
     */
    @Override
    public double getArea() {
        return 0;
    }

    /**
     * Calculate the parameter
     *
     * @return
     */
    @Override
    public double getPerimeter() {
        return 0;
    }

    @Override
    public void display() {

    }
}
