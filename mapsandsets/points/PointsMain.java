package mapsandsets.points;
import java.util.Set;
import java.util.HashSet;

public class PointsMain {
    public static void main(String[] args){
        Set<PointClass> pointcl = new HashSet<>();
        HashSet<PointRecord> pointrc = new HashSet<>();

        pointcl.add(new PointClass(1, 2));
        pointcl.add(new PointClass(1, 2));
        pointcl.add(new PointClass(3, 4));
        pointrc.add(new PointRecord(1, 2));
        pointrc.add(new PointRecord(1, 2));
        pointrc.add(new PointRecord(3, 4));


        System.out.println("Class: size=" + pointcl.size() + " contains (1, 2)? " + pointcl.contains(new PointClass(1, 2)));
        System.out.println("Record: size=" + pointrc.size() + " contains (1, 2)? " + pointrc.contains(new PointRecord(1, 2)));
    }
}
