package Vehicles;

import Engine.PhysicsIntegrator;

import java.awt.*;
import java.awt.geom.Point2D;
import Elements.*;

public class ShipMode extends PlayerVehicle {
    private static final double THRUST_ACCELERATION = -20.0;
    public ShipMode(Point2D velocity, Shape collisionHitBox,double rotationAngle){
       super(velocity, collisionHitBox, rotationAngle);
    }
    public void thrust(double dt){
        integrator.modifyVelocityY(velocity, THRUST_ACCELERATION, dt);
    }
    public void descend(double dt){
        integrator.modifyVelocityY(velocity, 0, dt);
    }
    @Override
    public void handleVelocity(double dt, boolean isJumpPressed){
        if (isJumpPressed){
            thrust(dt);
        } else{
            descend(dt);
        }
    }
    @Override
    public void handleRotationAngle(double dt){
        double rawAngle = Math.toDegrees(Math.atan2(velocity.getY(), velocity.getX()));
        rotationAngle = Math.clamp(rawAngle, -45.0, 45.0);
    }
    @Override
    public void handleCollision(TrackElement e){

    }
}
