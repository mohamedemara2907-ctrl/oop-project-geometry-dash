package Elements;

import Vehicles.PlayerVehicle;

import java.awt.*;

public abstract class TrackElement {
    protected double x;
    protected double y;
    protected double height;
    protected double width;
    protected Shape hitBox;

    public TrackElement(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.height = height;
        this.width = width;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double getHeight() {
        return this.height;
    }

    public double getWidth() {
        return this.width;
    }

    public void scrollTrack(double speed, double dt) {
        this.x -= speed * dt;
        updateHitBox();
    }

    public Shape getHitBox() {
        return hitBox;
    }

    protected abstract void updateHitBox();

    public abstract void onCollision(PlayerVehicle vehicle);
}
