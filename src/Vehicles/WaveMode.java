package Vehicles;

import java.awt.*;
import java.awt.geom.Point2D;
import Elements.*;

public class WaveMode extends PlayerVehicle {
    private double speed;
    private Point2D directionVector;

    public WaveMode(Point2D velocity, Shape collisionHitBox, double rotationAngle){
        super(velocity, collisionHitBox, rotationAngle);
        this.speed = velocity.getX();
        this.directionVector = new Point2D.Double(1,1);
    }


    public void climb(){
        directionVector.setLocation(1, -1);
        velocity.setLocation(speed * directionVector.getX(), speed * directionVector.getY());
    }

    public void dive(){
        directionVector.setLocation(1, 1);
        velocity.setLocation(speed * directionVector.getX(), speed * directionVector.getY());
    }
    @Override
    public void handleVelocity(double dt, boolean isJumpPressed){
        if (isJumpPressed){
            climb();
        }
        else{
            dive();
        }
    }
    @Override
    public void handleRotationAngle(double dt) {
        if ((velocity.getY())<0){
            rotationAngle = -45;
        } else if ((velocity.getY())>0){
            rotationAngle = 45;
        } else {
            rotationAngle = 0;
        }
    }
    @Override
    public void handleCollision(TrackElement e){

    }
    @Override
    public void applySpeedMultiplier(double multiplier) {
        super.applySpeedMultiplier(multiplier);
        this.speed = velocity.getX();
    }

}
