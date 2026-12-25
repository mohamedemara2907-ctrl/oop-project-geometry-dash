package Elements;

import Vehicles.PlayerVehicle;

import java.awt.*;

public class SpeedPortal extends Portal {
    private double speedMultiplier;

    public SpeedPortal(Color color, double x, double y, double width, double height, double speedMultiplier) {
        super(color, x, y, width, height);
        this.speedMultiplier = speedMultiplier;
    }

    // TODO: add level as parameter
    public void shiftScrollSpeed() {
    }

    public void onCollision(PlayerVehicle playerVehicle) {
    }

    public void updateHitBox() {
    }
}
