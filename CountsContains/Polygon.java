package CountsContains;

public abstract class Polygon {
    protected double x;
    protected double y;
    protected double length;
    protected int sides;
    
    /**
    * Létrehoz egy új szabályos síkidomot a megadott középponttal és oldalhosszal/sugárral.
    * 
    * @param x a síkidom középpontjának X koordinátája
    * @param y a síkidom középpontjának Y koordinátája
    * @param length a síkidom oldalhossza (kör esetén a sugara)
    */
    public Polygon(double x, double y, double length){
        this.x = x;
        this.y = y;
        this.length = length;
    }
    
    /**
     * Az oldalak számából megadja a csúcsok koordinátáit, úgy hogy a köré
     * írható kör sugarát és a középponti szöget használja fel. Segéd metódus
     * a containsPoint-nak.
     * 
     * @return A sokszög csúcsainak koordinátája egy n*2-es tömbben,
     * úgy hogy a jobb alsó csúcs az első a tömbbe majd óramutató járásával
     * megegyezően halad.
     */
    protected double[] getPoints(){
        int n = sides;
        double points[] = new double[n*2];
        double R = length/(2 * Math.sin(Math.PI/n));
        double dAlfa = (2 * Math.PI)/n;
        double alfa0 = -Math.PI / 2.0 + Math.PI / n;
        for(int k = 0; k < n; k++){
            double alfaK = alfa0 + k * dAlfa;
            double xK = this.x + R * Math.cos(alfaK);
            double yK = this.y + R * Math.sin(alfaK);
            points[k*2] = xK;
            points[k*2+1] = yK;
        }
        return points;
    }
    
    /**
     * Eldönti, hogy az adott pont benne van-e a síkidomban. Ehhez az élen
     * lévő két csúcs által meghatározott vektor és az adott pontba mutató
     * vektorok vektoriális szorzatát vizsgálja.
     * 
     * @param x Adott pont X koordinátája.
     * @param y Adott pont Y koordinátája.
     * @return Benne van-e az adott pont a síkidomban.
     */
    public boolean containsPoint(double x, double y) {
        double[] points = getPoints();
        int n = sides;
        for(int k = 0; k < n; k++){
            int nextK = (k + 1)%n;
            double x1 = points[k*2];
            double y1 = points[k*2+1];
            double x2 = points[nextK*2];
            double y2 = points[nextK*2+1];
            double D = (x2 - x1)*(y - y1)-(y2 - y1)*(x - x1);
            if(D < 0){
                return false;
            }
        }
        return true;
    }
}
