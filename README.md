Kathi Péter  

## Leírás

A program célja, hogy egy szöveges fájlból beolvasott szabályos síkidomokról (kör, szabályos háromszög, négyzet, szabályos hatszög) eldöntse, hány darab tartalmazza a felhasználó által megadott síkbeli pontot. A bemeneti fájl első sora az alakzatok darabszámát adja meg, a további sorok pedig a típusjelölést, a középpont koordinátáit, valamint a sugár vagy az oldalhossz értékét tartalmazzák. A sokszögek elhelyezkedésénél feltesszük, hogy a legalsó oldaluk párhuzamos a vízszintes tengellyel, és minden további csúcsuk e felett helyezkedik el. Az objektumorientált tervezés jegyében az egyes síkidomokat egy közös ősosztályból származtatva, egységesen kell kezelni a programban.

## Program tervezete

A projektet objektum elvű programozással terveztem meg. Készítettem egy Polygon absztrakt ősosztályt, amely tartalmazza a közös tulajdonságokat mint a középpont koordinátája, illetve az oldalhossz nagysága vagy a kör esetében a sugár hossza. Ezen felül még tartalmaz kettő metódust, az egyik a feladathoz szükséges eldöntést végzi míg a másik ennek segédmetódusa. Az egyes specifikus síkidomok (kör, háromszög, négyzet, hatszög) ebből származtatom le. Az adatokat fájlból olvasom be, majd egy listában tárolom a síkidomok adatait későbbi feldolgozásra.

## Osztálydiagram

```mermaid
classDiagram
    direction RL
    class Polygon {
        <<abstract>>
        # x: double
        # y: double
        # length: double
        # sides: int
        + Polygon(x: double, y: double, length: double)
        # getPoints() : double[]
        + containsPoint(x: double, y: double) : boolean
    }
    class Circle {
        + Circle(x: double, y: double, length: double)
        + containsPoint(x: double, y: double) : boolean
    }
    class Triangle {
        + Triangle(x: double, y: double, length: double)
    }
    class Square {
        + Square(x: double, y: double, length: double)
    }
    class Hexagon {
        + Hexagon(x: double, y: double, length: double)
    }

    Circle --|> Polygon
    Triangle --|> Polygon
    Square --|> Polygon
    Hexagon --|> Polygon
```

## Típusok osztályleírása

**Polygon:**  
Absztrakt ősosztály, amely egybefogja a síkidomok közös logikáját, megvizsgálja a pont tartalmazását a síkidomon belül.Adatttagjai az x és y a középpont koordinátái, length az oldalhossz vagy a kör esetében a sugár hossza és a sides az oldalak számát jelöli.

**Triangle/Square/Hexagon:**  
Az ősosztály specifikus megvalósításai, egyedüli feladatuk a sides adattag megfelelő beállítása a konstruktorba.

**Circle:**  
A Polygon osztály kör megvalósítása. Sokszögként kezeljük a programba de a pontvizsgálatot felülírjuk nála saját képletet alkalmazva.

**Main:**  
A felhasználói interakcióért, fájlból való adatfeldolgozásért, hibakezelésért és az eredmények kiírásáért felelős.

## Tesztelési terv

| Teszteset rövid leírása | Teszt bemenet | Elvárt kimenet |
| :--- | :--- | :--- |
| Fájlba helyesen formázott adatok | Fájl: good.txt<br>Pont: (0;0) | Mind a 4 síkidomban benne van a pont |
| Fájl helytelenül formázva | Fájl: invalid.txt | Hibaüzenet: Hibás formátum! |
| Üres fájl | Fájl: empty.txt | Hibaüzenet: Hibás formátum! |
| Helyes formátumú de nem síkidomot leíró adat a fájlban | Fájl: nullLength.txt | Hibaüzenet: Nem pozitív hosszúság! |
| Adatok megadása normálalakba | Fájl: sci.txt<br>Pont: (0;0) | Kettőből csak az egyikbe van benne |
| Külső pont vizsgálata, a containsPoint metódus ciklusának korai megszakítása, return false ág | Fájl: good.txt<br>Pont: (15;0) | Egyik síkidomban sincs benne. |
| Pont pontosan azélen, D >= 0 feltétel tesztelése | Fájl: edge.txt<br>Pont: (0;0) | Benne van a sokszögben |
