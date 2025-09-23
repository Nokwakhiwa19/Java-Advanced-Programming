package Chapter7.Inheritance;

public class MyShapeRunner {
    public static void main(String[] args) {

        MyRectangle rectangle = new MyRectangle(9, 4);
        rectangle.display("Rectangle");

        MySquare square = new MySquare(6);
        square.display("Square");

        MyTriangle triangle = new MyTriangle(10, 8);
        triangle.display("Triangle");

        MyCircle circle = new MyCircle(7);
        circle.display("Circle");

        MyParallelogram para = new MyParallelogram(12, 5);
        para.display("Parallelogram");

    }
}

