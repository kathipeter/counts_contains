package CountsContains;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Polygon> polygons = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        double x = 0,y = 0;
        
        
        System.out.print("Fajl neve: ");
        String filename = sc.nextLine();
        processFile(filename, polygons);
        
        
        System.out.print("X Y pont koordinataja: ");
        String input = sc.nextLine();
        String[] coords = input.split(" ");
        try{
            x = Double.parseDouble(coords[0]);
            y = Double.parseDouble(coords[1]);
        }
        catch(NumberFormatException e){
            System.out.println("Helytelen koordinata input!");
            System.exit(-1);
        }
        
        
        System.out.println("Osszesen " + getContains(polygons, x, y) + " darab sikidom tartalmazza a pontot.");
    }
    
    /**
     * A fájlban lévő síkidomokat teszi bele egy listába. Egy try-with-resources
     * blokkba nyitja meg a fájlt amiben aztan egy for ciklus segítségével megy
     * végig a fájl sorain és dolgozza fel a síkidomok adatait, lehetséges
     * hibák lekezelésével.
     * @param filename A formázott adatokat tartalmazó fájl neve.
     * @param polygons Egy Polygon-okat tartalmazó lista amit a metódus tölt fel
     * síkidomokkal.
     */
    private static void processFile(String filename, List<Polygon> polygons){
        try(Scanner sc = new Scanner(new BufferedReader(new FileReader(filename)))){
            int polygonNum = sc.nextInt();
            for(int i = 0; i < polygonNum; i++){
                Polygon polygon;
                double length,x,y;
                switch(sc.next()){
                    case "C":
                        x = sc.nextDouble();
                        y = sc.nextDouble();
                        length = sc.nextDouble();
                        if(length > 0){
                            polygon = new Circle(x,y,length);
                        }
                        else{
                            throw new IllegalArgumentException();
                        }
                        break;
                    case "T":
                        x = sc.nextDouble();
                        y = sc.nextDouble();
                        length = sc.nextDouble();
                        if(length > 0){
                            polygon = new Triangle(x,y,length);
                        }
                        else{
                            throw new IllegalArgumentException();
                        }
                        break;
                    case "S":
                        x = sc.nextDouble();
                        y = sc.nextDouble();
                        length = sc.nextDouble();
                        if(length > 0){
                            polygon = new Square(x,y,length);
                        }
                        else{
                            throw new IllegalArgumentException();
                        }
                        break;
                    case "H":
                        x = sc.nextDouble();
                        y = sc.nextDouble();
                        length = sc.nextDouble();
                        if(length > 0){
                            polygon = new Hexagon(x,y,length);
                        }
                        else{
                            throw new IllegalArgumentException();
                        }
                        break;
                    default:
                        throw new NoSuchElementException();
                }
                polygons.add(polygon);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fajl nem talalhato!");
            System.exit(-1);
        } catch (NoSuchElementException e){
            System.out.println("Hibas formatum!");
            System.exit(-1);
        } catch (IllegalArgumentException e){
            System.out.println("Nem pozitiv hosszusag!");
            System.exit(-1);
        }
        
    }
    
    /**
     * Meghatározza hány síkidomba van benne az adott pont egy megszámlálás
     * tételével. Ez a metódus válaszol a feladatban feltett fő kérdésre.
     * @param polygons Egy lista amelyben síkidomok vannak.
     * @param x Adott pont X koordinátája.
     * @param y Adott pont Y koordinátája.
     * @return Hány síkidomba van benne az adott pont.
     */
    private static int getContains(List<Polygon> polygons, double x, double y){
        int containsNum = 0;
        for(Polygon polygon : polygons){
            if(polygon.containsPoint(x, y)){
                containsNum++;
            }
        }
        return containsNum;
    }
    
}
