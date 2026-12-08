package CountsContains;

public class Hexagon extends Polygon{

    public Hexagon(double x, double y, double length) {
        super(x, y, length);
        sides = 6;
    }
    
    @Override
    public String toString(){
        return "Hexagon (" + this.x + ";" + this.y + ") " + this.length;
    }
}
