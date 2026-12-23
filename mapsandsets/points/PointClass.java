package mapsandsets.points;

import java.util.Objects;

public class PointClass {
    private final int x;
    private final int y;

    PointClass(int x, int y){
        this.x = x;
        this.y = y;
    }


    @Override
    public String toString(){
        return "(" + x + ", " + y + ")";

    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PointClass p && x == p.x && y == p.y;   // same x and same y → equal
    }

    @Override
    public int hashCode(){
        return Objects.hash(x, y);
    }
}
