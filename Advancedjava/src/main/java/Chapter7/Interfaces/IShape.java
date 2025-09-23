package Chapter7.Interfaces;

public interface IShape {

    /**
     * Apply paint on the shape
     * @params color The color of the paint
     * @return
     */
    double getArea();

    /**
     * Calculate the parameter
     * @return
     */
    double getPerimeter();
    void display();
}
