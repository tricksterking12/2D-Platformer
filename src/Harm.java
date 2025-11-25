import java.awt.*;

public class Harm {

    private Color color;
    private double x;   //bottom left corner
    private double y;   //bottom left corner
    private double width;
    private double height;
    private String type;
    private String collisionBox;
    private double outlineRadius = 0.05;
    private double borderWidth = 0.5;

    public Harm( double x, double y, double width, double height, String type) {


        this.x = x;
        this.y =y;
        this.width = width;
        this. height = height;
        this.type = type;

        //set collisionBox Based on type
        switch (type) {
            case "PLATFORM":
                collisionBox = "rectangle";
                break;
            case "SPIKE":
                collisionBox = "triangle";
                break;
            case "":
                collisionBox = "N/A";
                break;
            default:
                this.collisionBox = "rectangle";
                break;
        }


    }

    public int damage() {
        return 10;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    public String getType() {
        return type;
    }

    public void draw() {

        double drawCordX = x + (width / 2);
        double drawCordY = y + (height / 2);
        double halfWidth = width / 2;
        double halfHeight = height / 2;

        switch (collisionBox) {
            case "rectangle":

                //draw inside
                StdDraw.setPenColor(Color.darkGray);
                StdDraw.filledRectangle(drawCordX, drawCordY, halfWidth, halfHeight);

                //draw outline
                StdDraw.setPenColor( Color.lightGray );
                StdDraw.filledRectangle(drawCordX, drawCordY, halfWidth - borderWidth, halfHeight - borderWidth);
                break;
            case "triangle":

                //spike color
                StdDraw.setPenColor( Color.red );

                double[] triangleX = new double[3];
                double[] triangleY = new double[3];

                // Base vertices on the bottom edge (y)
                triangleX[0] = x;
                triangleY[0] = y;

                // Top-right vertex is the peak
                triangleX[1] = x + halfWidth;
                triangleY[1] = y + height;

                // Bottom-right vertex
                triangleX[2] = x + width;
                triangleY[2] = y;

                StdDraw.filledPolygon(triangleX, triangleY);
                break;
            case "N/A":
                StdDraw.filledRectangle(0, 0, Start.xMax, Start.yMax);
        }






    }


}
