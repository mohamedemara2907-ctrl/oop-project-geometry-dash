package Vehicles;

import java.awt.*;
import java.awt.geom.Point2D;

import Elements.TrackElement;
import Engine.*;

public abstract class PlayerVehicle {
    protected Point2D velocity;
    protected double rotationAngle;
    protected Shape collisionHitBox;
    protected Point2D[] particleTrail;
    protected boolean isAlive = true;
    protected boolean isOnGround = true;
    protected PhysicsIntegrator integrator;
    protected double basespeed;
    protected boolean gravityInverted;

    public PlayerVehicle(Point2D velocity, Shape collisionHitBox, double rotationAngle) {
        this.velocity = velocity;
        this.rotationAngle = rotationAngle;
        this.collisionHitBox = collisionHitBox;
        this.integrator = new PhysicsIntegrator(9.8);
        this.basespeed = velocity.getX();
    }

    public PlayerVehicle(Point2D velocity, Shape collisionHitBox) {
        this(velocity, collisionHitBox, 0);
    }

    public PlayerVehicle(Point2D velocity) {
        this(velocity, null, 0);
    }

    public abstract void handleVelocity(double dt, boolean isJumpPressed);
    public void handleParticleTrail(){

    }
    public abstract void handleCollision(TrackElement e);
    public abstract void handleRotationAngle(double dt);

    public Shape getCollisionHitBox(){
        return collisionHitBox;
    }
    public boolean isAlive() {
        return isAlive;
    }
    public boolean isOnGround() {
        return isOnGround;
    }
    public Point2D getVelocity() {
        return velocity;
    }
    public double getRotationAngle() {
        return rotationAngle;
    }

    public PhysicsIntegrator getIntegrator() {
        return integrator;
    }
    public void invertGravity(){
        integrator.invertGravity();
        gravityInverted = !gravityInverted;
        isOnGround = !isOnGround;
    }
    public void applySpeedMultiplier(double multiplier) {
        velocity.setLocation(basespeed * multiplier, velocity.getY());
    }

}
