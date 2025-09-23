package Chapter7.Encapsulation;

import Chapter7.Abstraction.MyShape;

public class ShapeRunner {
    public static void main(String[] args){
        MyRectangle objRec = new MyRectangle(5,9);
        objRec.display();
        objRec.draw();

    }
}
