package Chapter7.Inheritance;

public class MySquare extends MyShape
{
    private int side;


    public MySquare(int side){
        super(side, side);
        this.side = side;
    }

    @Override
    public double calcArea(){
        return this.side * this.side;
    }

    @Override
    public void display(String shape){
        System.out.println("================" + shape + "===============");
        System.out.println("Side: " + this.side);
        System.out.println("Area: " + this.calcArea());
    }
}
