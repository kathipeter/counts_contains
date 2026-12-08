package CountsContains;

public class Square extends Polygon{

    public Square(double x, double y, double length) {
        super(x, y, length);
        sides = 4;
    }
    
    @Override
    public String toString(){
        return "Square (" + this.x + ";" + this.y + ") " + this.length;
    }
}
