package objects.rectangle;

public class rectangle {
    double width;
    double height;

    rectangle(double width, double height){
        this.width = width;
        this.height = height;
    }

    double area(){
        return width * height;
    }

    double premimetr(){
        return 2 * (width + height);
    }

    boolean isSquare(){
        return width == height;
    }
    void scale(double factor){
        width *= factor;
        height *= factor;
    }

    @Override
    public String toString(){
        return("Rectangle " + width + " x " + height);
    }
}
