package CountsContains;

public class Circle extends Polygon{

    public Circle(double x, double y, double length) {
        super(x, y, length);
    }

    /**
     * A kör egyenletébe való behelyettesítéssel vizsgálja, hogy az adott pont
     * benne van-e a körbe.
     * @param x Adott pont X koordinátája.
     * @param y Adott pont Y koordinátája.
     * @return Benne van-e az adott pont a körbe.
     */
    @Override
    public boolean containsPoint(double x, double y) {
        double u = this.x;
        double v = this.y;
        double r = this.length;
        return Math.pow((x-u), 2) + Math.pow((y-v), 2) <= Math.pow(r, 2);
    }
    
    @Override
    public String toString(){
        return "Circle (" + this.x + ";" + this.y + ") " + this.length;
    }
}
