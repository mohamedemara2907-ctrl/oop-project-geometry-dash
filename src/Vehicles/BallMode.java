package Vehicles;

import Elements.TrackElement;

import java.awt.*;
import java.awt.geom.Point2D;
import Engine.*;

public class BallMode extends PlayerVehicle {
    private static final double SPIN_SPEED = 360.0;
    public BallMode(Point2D velocity, Shape collisionHitBox, double rotationAngle, double x, double y, double width, double height) {
        super(velocity, collisionHitBox, rotationAngle,x ,y, width, height);
    }

    @Override
    public void handleVelocity(double dt, boolean isJumpPressed){
        if (isJumpPressed && isOnGround){
            invertGravity();
            isOnGround=false;
        } else if (!isOnGround){
            integrator.modifyVelocityY(velocity, 0, dt);
        }
    }
    @Override
    public void handleRotationAngle(double dt){
        rotationAngle = (rotationAngle + SPIN_SPEED * dt) % 360;
    }
    
}
