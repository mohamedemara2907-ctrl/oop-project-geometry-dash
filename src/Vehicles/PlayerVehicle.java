package Vehicles;

import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

import Elements.TrackElement;
import Engine.*;

import java.util.ArrayList;
import java.util.List;

public abstract class PlayerVehicle {
    protected Point2D velocity;
    protected double rotationAngle;
    protected Shape collisionHitBox;
    protected List<Point2D> particleTrail;
    protected boolean isAlive = true;
    protected boolean isOnGround = true;
    protected PhysicsIntegrator integrator;
    protected double basespeed;
    protected boolean gravityInverted;
    protected double x;
    protected double y;
    protected double height;
    protected double width;
    private static final int MAX_TRAIL_LENGTH = 25;

    public PlayerVehicle(Point2D velocity, Shape collisionHitBox, double rotationAngle, double x, double y, double width, double height) {
        this.velocity = velocity;
        this.rotationAngle = rotationAngle;
        this.collisionHitBox = collisionHitBox;
        this.integrator = new PhysicsIntegrator(9.8);
        this.basespeed = velocity.getX();
        this.x = x;
        this.y = y;
        this.height = height;
        this.width = width;
        this.particleTrail = new ArrayList<>();
        if (collisionHitBox == null){
            handleCollisionHitBox();
        }
    }


    public abstract void handleVelocity(double dt, boolean isJumpPressed);
    public void handleCollision(TrackElement e){
        if (e != null){
            e.onCollision(this);
        }
    }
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
        isOnGround = false;
    }
    public void applySpeedMultiplier(double multiplier) {
        velocity.setLocation(basespeed * multiplier, velocity.getY());
    }
    public void setX(double x) {
        this.x = x;
        handleCollisionHitBox();
    }
    public void setY(double y) {
        this.y = y;
        handleCollisionHitBox();
    }
    public void setHeight(double height) {
        this.height = height;
        handleCollisionHitBox();
    }
    public void setWidth(double width) {
        this.width = width;
        handleCollisionHitBox();
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public double getHeight() {
        return height;
    }
    public double getWidth() {
        return width;
    }
    public void handleCollisionHitBox(){
        this.collisionHitBox = new Rectangle2D.Double(x, y, width, height);
    }
    public boolean isGravityInverted() {
        return gravityInverted;
    }
    public void land(double surfacey){
        this.y = surfacey;
        this.isOnGround = true;
        velocity.setLocation(velocity.getX() ,0);
        handleCollisionHitBox();
    }
    public void setonground(boolean isOnGround) {
        this.isOnGround = isOnGround;
    }
    public void die(){
        this.isAlive = false;
    }
    public void handleParticleTrail() {
        particleTrail.add(new Point2D.Double(x + width / 2.0, y + height / 2.0));
        if (particleTrail.size() > MAX_TRAIL_LENGTH) {
            particleTrail.remove(0);
        }
    }
    public List<Point2D> getParticleTrail() {
        return particleTrail;
    }
    public void applyBoost(double boostStrength){
        if (!gravityInverted){
            velocity.setLocation(velocity.getX() , -boostStrength);
        } else{
            velocity.setLocation(velocity.getX() , boostStrength);
        }
        isOnGround = false;
        handleCollisionHitBox();
    }
    public void reset(double startX, double startY){
        this.x = startX;
        this.y = startY;
        handleCollisionHitBox();
        velocity.setLocation(basespeed, 0);
        this.rotationAngle = 0;
        this.isAlive = true;
        this.isOnGround = true;
        if (gravityInverted){
            gravityInverted = false;
            integrator.invertGravity();
        }
        particleTrail.clear();
    }

}
