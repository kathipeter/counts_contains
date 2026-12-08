package CountsContains;

public class Triangle extends Polygon{

    public Triangle(double x, double y, double length) {
        super(x, y, length);
        sides = 3;
    }
    
    @Override
    public String toString(){
        return "Triangle (" + this.x + ";" + this.y + ") " + this.length;
    }
}
