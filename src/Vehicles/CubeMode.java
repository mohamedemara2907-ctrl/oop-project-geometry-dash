package Vehicles;

import java.awt.*;
import java.awt.geom.Point2D;
import Elements.TrackElement;

public class CubeMode extends PlayerVehicle {
    private static final double JUMP_VELOCITY = -15.0;
    private static final double SPIN_SPEED = 360.0;
    public CubeMode(Point2D velocity, Shape collisionHitBox ,double rotationAngle){
        super(velocity, collisionHitBox, rotationAngle);
    }
    @Override
    public void handleVelocity(double dt, boolean isJumpPressed){
        if (isJumpPressed && isOnGround){
            velocity.setLocation(velocity.getX(), JUMP_VELOCITY);
            isOnGround = false;
        } else if (!isOnGround()){
            integrator.modifyVelocityY(velocity, 0, dt);
        }
    }
    @Override
    public void handleRotationAngle(double dt){
        if (!isOnGround){
            rotationAngle = (rotationAngle + SPIN_SPEED * dt) % 360;
        } else {
            rotationAngle = Math.round(rotationAngle / 90.0) * 90.0 % 360;
        }
    }
    public void land(){
        velocity.setLocation(velocity.getX(), 0);
        isOnGround = true;
    }
    @Override
    public void handleCollision(TrackElement e){

    }
}
