package Elements;

import Vehicles.PlayerVehicle;

import java.awt.*;

public class GravityPortal extends Portal{
    public GravityPortal(Color color, double x, double y, double width, double height){
        super(color,  x, y, width, height);
    }

    @Override
    public void applyEffect(PlayerVehicle vehicle){
        vehicle.invertGravity();
    }
}
