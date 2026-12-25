package Elements;

import Vehicles.PlayerVehicle;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public abstract class Portal extends TrackElement{
    private Color color;
    protected boolean isActivated;

    public Portal(Color color, double x, double y, double width, double height) {
        super(x, y, width, height);
        this.color = color;
        this.hitBox = new Rectangle2D.Double(x, y, width, height);
    }
    public  Color getColor() {
        return color;
    }
    @Override
    protected void updateHitBox() {
        this.hitBox = new Rectangle2D.Double(x, y, width, height);
    }
    public boolean isActivated(){
        return isActivated;
    }
    @Override
    public void onCollision(PlayerVehicle vehicle) {
        if (!isActivated) {
            applyEffect(vehicle);
            isActivated = true;
        }
    }

    protected abstract void applyEffect(PlayerVehicle vehicle);

}
