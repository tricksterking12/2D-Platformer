import java.awt.*;

public class GameObject {

    protected double x;
    protected double y;
    protected double width;
    protected double height;
    protected String type;
    protected String collisionBox;
    protected double borderWidth = 0.5;
    protected int damage = 0;

    public GameObject(double x, double y, double width, double height, String type) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.type = type;

        // Set collisionBox Based on type
        switch (type) {
            case "PLATFORM":
                this.collisionBox = "rectangle";
                break;
            case "SPIKE":
                this.collisionBox = "triangle";
                this.damage = 1;
                break;
            case "":
                this.collisionBox = "N/A";
                break;
            default:
                this.collisionBox = "rectangle";
                break;
        }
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

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public void draw() {
        double drawCordX = x + (width / 2);
        double drawCordY = y + (height / 2);
        double halfWidth = width / 2;
        double halfHeight = height / 2;

        switch (collisionBox) {
            case "rectangle":
                // Draw inside
                StdDraw.setPenColor(Color.darkGray);
                StdDraw.filledRectangle(drawCordX, drawCordY, halfWidth, halfHeight);

                // Draw outline
                StdDraw.setPenColor(Color.lightGray);
                StdDraw.filledRectangle(drawCordX, drawCordY, halfWidth - borderWidth, halfHeight - borderWidth);
                break;
            case "triangle":
                // Spike color
                StdDraw.setPenColor(Color.red);

                double[] triangleX = { x, x + halfWidth, x + width };
                double[] triangleY = { y, y + height, y };

                StdDraw.filledPolygon(triangleX, triangleY);
                break;
            case "N/A":
                StdDraw.filledRectangle(0, 0, Start.xScale, Start.yScale);
                break;
        }
    }
}
