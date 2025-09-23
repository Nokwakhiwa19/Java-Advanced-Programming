package Chapter7.Abstraction;

/**
 * @Nokwakhiwa Mazibuko
 */
public abstract class MyShape {
    /**
     * calculate arrea
     * @return the area as a {@code double}
     * @return
     */
    public abstract double calcArea();

    /**
     * calculate area
     * @return a perimeter as a{@double code }
     * @return
     */
    public abstract  double calPerimeter();
    /**
     * Display parameter as a @double
     */

    // Fixed typo: calPerimeter → calcPerimeter and implemented correctly
    public abstract double calcPerimeter();

    /**
     * display the details of the shape
     * @param shapeType the type of shape
     * @param shapeType
     */
    public abstract void display(String shapeType);

    public abstract void display();

    /**Draw a shape
     *
     */

    public abstract void draw();

}

