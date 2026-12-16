public class Circle extends Figure {

    private Point center;
    private int radius;

    public Circle(int x, int y, int radius) {
        this.center = new Point(x, y);
        this.radius = radius;
    }

    @Override
    public void draw(String indent) {
        System.out.println(indent + "Circle center="
                + center.coords() + " r=" + radius);

    }

    @Override
    public void translate(int dx, int dy) {
        center.translate(dx, dy); // only the center moves,
    } // the radius is unchanged

}