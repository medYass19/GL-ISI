
public abstract class Figure{
    public abstract void draw(String indent);
    public abstract void translate(int dx,int dy);
    public void add(Figure f) {

        throw new UnsupportedOperationException("A simple figure cannot contain figures");

    }
}