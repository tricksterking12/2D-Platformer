import java.awt.*;
import java.awt.geom.Rectangle2D;

public class Button {

    private final Rectangle2D.Double bounds;
    private final String text;
    private final Color buttonBackgroundColor = Color.LIGHT_GRAY;
    private final Color buttonOutlineColor = Color.DARK_GRAY;
    private final Color buttonTextColor = Color.BLACK;
    private final type btnType;

    public enum type{
        Push,
        Toggle,
        Switch
    }

    //Button Constructor
    public Button (String text, type type, double x, double y, double width, double height) {
        this.text = text;
        this.btnType = type;
        this.bounds =new Rectangle2D.Double(x, y, width, height);
    }

    public void draw () {

        //Draw Background
        StdDraw.setPenColor(buttonBackgroundColor);
        StdDraw.filledRectangle(bounds.getCenterX(), bounds.getCenterY(), bounds.getWidth() / 2.0, bounds.getHeight() / 2.0);

        //Draw Outline
        StdDraw.setPenColor(buttonOutlineColor);
        StdDraw.rectangle(bounds.getCenterX(), bounds.getCenterY(), bounds.getWidth() / 2.0, bounds.getHeight() / 2.0);

        //Draw text
        StdDraw.setPenColor(buttonTextColor);
        StdDraw.text(bounds.getCenterX(), bounds.getCenterY(), this.text);

    }

    //checks location for button
    public boolean contains (double x, double y) {
        return  this.bounds.contains(x, y);
    }

    public String getText () {
        return text;
    }

    public type getType () {
        return btnType;
    }

    }
