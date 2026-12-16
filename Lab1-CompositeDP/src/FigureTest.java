public class FigureTest {

    public static void main(String[] args) {

// 1. a composite "face" made of 3 simple figures
        CompositeFigure face = new CompositeFigure("face");
        face.add(new Circle(0, 0, 10)); // head
        face.add(new Point(-3, 2)); // left eye
        face.add(new Point(3, 2)); // right eye

// 2. a composite that contains a composite

        CompositeFigure drawing = new CompositeFigure("drawing");
        drawing.add(face); // nested
        drawing.add(new Line(-10, -12, 10, -12)); // ground

// 3. ONE call draws the whole tree

        drawing.draw("");
// 4. ONE call moves every figure of the tree
        System.out.println(">> translate(5, 5)");
        drawing.translate(5, 5);
        drawing.draw("");

// 5. a leaf refuses children (safety)

        try {
            new Point(0, 0).add(new Point(1, 1));
        } catch (UnsupportedOperationException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

} 