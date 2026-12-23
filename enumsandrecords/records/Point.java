package enumsandrecords.records;

public record Point(int x, int y) {

    public double distanceTo(Point other) {
        int dx = other.x() - x;
        int dy = other.y() - y;
        return Math.sqrt(dx * dx + dy * dy);
    }   


    public Point moveBy(int dx, int dy) {
        return new Point(x + dx, y + dy);
    }
}
