package Elements;

import Vehicles.PlayerVehicle;

import java.awt.*;

public class GravityPortal extends Portal {
    public GravityPortal(Color color, double x, double y, double width, double height) {
        super(color, x, y, width, height);
    }

    public void visit(PlayerVehicle vehicle) {
        // Use player vehicle to change to ball mode and invert gravity
    }

    public void onCollision(PlayerVehicle vehicle) {
    }

    public void updateHitBox() {
    }
}
