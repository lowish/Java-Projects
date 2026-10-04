package Interface.Areas;

public class Square implements PolygonInterface{
    private double side;
    
    
    public Square(double side) {
        this.side = side;
    }
    @Override 
    public double getArea() {
        return side * side;
    }
    
    @Override
    public double getPerimeter() {
        return 4 * side;
    }
}