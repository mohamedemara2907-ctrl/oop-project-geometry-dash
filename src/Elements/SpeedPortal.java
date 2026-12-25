package Elements;

import java.awt.*;
import Vehicles.*;

public class SpeedPortal extends  Portal{
    private double speedMultiplier;


    public SpeedPortal(Color color, double x, double y, double width, double height, double speedMultiplier) {
        super(color, x, y, width, height);
        this.speedMultiplier = speedMultiplier;
    }

// TODO: add level as parameter
    public void shiftScrollSpeed(PlayerVehicle vehicle){
        vehicle.applySpeedMultiplier(speedMultiplier);
    }
    public double  getSpeedMultiplier() {
        return speedMultiplier;
    }
    @Override
    public void applyEffect(PlayerVehicle vehicle) {
        shiftScrollSpeed(vehicle);
    }
}
