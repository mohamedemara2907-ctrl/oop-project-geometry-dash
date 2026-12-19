package Elements;

import java.awt.*;

public class SpeedPortal extends  Portal{
    private double speedMultiplier;

    public SpeedPortal(Color color,  double speedMultiplier){
        super(color);
        this.speedMultiplier = speedMultiplier;
    }

// TODO: add level as parameter
    public void shiftScrollSpeed(){}
}
