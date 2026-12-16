import java.util.List;
import java.util.ArrayList;

public class CompositeFigure extends Figure {

    private String name;

// typed by the ABSTRACTION Figure, not by Point/Line...
    private List<Figure> children = new ArrayList<>();

    public CompositeFigure(String name) {
        this.name = name;

    }

    @Override

    public void add(Figure f) { // overrides the
        children.add(f); // "refused" version
    }

    public void remove(Figure f) {
        children.remove(f);
    }

    @Override
    public void draw(String indent) {
        System.out.println(indent + "Composite \""
                + name + "\" {");
        for (Figure child : children) {
            child.draw(indent + " "); // polymorphic call:
        } // leaf or composite?
        System.out.println(indent + "}"); // we don't care!
    }

    /** Translate = translate every child. */

    @Override
    public void translate(int dx, int dy) {
        for (Figure child : children) {
            child.translate(dx, dy); // recursion happens
        } // naturally here

    }

}