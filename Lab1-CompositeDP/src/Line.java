public class Line extends Figure {

    private Point start;
    private Point end;

    public Line(int x1, int y1, int x2, int y2) {
        start = new Point(x1, y1); // created inside
        end = new Point(x2, y2); // = composition
    }

    @Override
    public void draw(String indent) {
        System.out.println(indent + "Line " + start.coords()
                + " -> " + end.coords());
    }

    @Override
    public void translate(int dx, int dy) {
        start.translate(dx, dy); // delegate to the
        end.translate(dx, dy); // two points
    }

}