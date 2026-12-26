package Vehicles;

import Engine.PhysicsIntegrator;

import java.awt.*;
import java.awt.geom.Point2D;
import Elements.*;

public class ShipMode extends PlayerVehicle {
    private static final double THRUST_ACCELERATION = -20.0;
    private static final double max_vertical_speed = 15.0;
    private static final double horizontal_speed = 10;
    public ShipMode(Point2D velocity, Shape collisionHitBox,double rotationAngle, double x, double y, double width, double height) {
       super(velocity, collisionHitBox, rotationAngle,  x, y, width, height);
    }
    public void thrust(double dt){
        if (gravityInverted){
            integrator.modifyVelocityY(velocity, -THRUST_ACCELERATION, dt);
        } else {
            integrator.modifyVelocityY(velocity, THRUST_ACCELERATION, dt);
        }
        velocity.setLocation(velocity.getX(), Math.clamp(velocity.getY(), -max_vertical_speed, max_vertical_speed));
        this.isOnGround = false;
    }
    public void descend(double dt){
        integrator.modifyVelocityY(velocity, 0, dt);
        velocity.setLocation(velocity.getX(), Math.clamp(velocity.getY(), -max_vertical_speed, max_vertical_speed));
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
        double speed = 0;
        if (velocity.getX()>0) {
            speed = velocity.getX();
        } else if (basespeed>0) {
            speed = basespeed;
        } else {
            speed = horizontal_speed;
        }
        double rawAngle = Math.toDegrees(Math.atan2(velocity.getY(), speed));
        rotationAngle = Math.clamp(rawAngle, -45.0, 45.0);
    }
}
