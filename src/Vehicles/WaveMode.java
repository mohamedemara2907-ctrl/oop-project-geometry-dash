package Vehicles;

import java.awt.*;
import java.awt.geom.Point2D;

public class WaveMode extends PlayerVehicle {
    private double speed;
    private Point2D directionVector;

    public WaveMode(Point2D velocity, Shape collisionHitBox, double rotationAngle){
        super(velocity, collisionHitBox, rotationAngle);
    }


    public void climb(){}

    public void dive(){}
}
