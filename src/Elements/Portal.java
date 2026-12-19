package Elements;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public abstract class Portal extends TrackElement{
    private Color color;

    public Portal(Color color, double x, double y, double width, double height) {
        super(x, y, width, height);
        this.color = color;
    }
    public  Color getColor() {
        return color;
    }
    @Override
    public Shape getHitBox(){
        return new Rectangle2D.Double(x, y, width, height);

    }

}
