public class Point extends Figure{
    private int x;
    private int y;


    public Point(int x,int y){
        this.x=x;
        this.y=y;
    }



    public String coords() {
        return "(" + x + "," + y + ")";
    }


     @Override
    public void draw(String indent) {
        System.out.println(indent + "Point " + coords());
    }

    @Override
    public void translate(int dx, int dy) {
        x += dx; // the only place where coordinates
        y += dy;
    }
}
