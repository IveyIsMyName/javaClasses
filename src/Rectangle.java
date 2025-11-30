public class Rectangle {
    double width;
    double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public Rectangle() {
        this.width = 1;
        this.height = 1;
    }

    double area() {
        return width * height;
    }

    double perimeter(){
        return 2 * (width + height);
    }
}
