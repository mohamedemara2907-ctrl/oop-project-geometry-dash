package Vehicles;

import Engine.PhysicsIntegrator;

import java.awt.*;
import java.awt.geom.Point2D;

public class ShipMode extends PlayerVehicle {
    private PhysicsIntegrator integrator;
    public ShipMode(Point2D velocity, Shape collisionHitBox,double rotationAngle, PhysicsIntegrator integrator){
       super(velocity, collisionHitBox, rotationAngle);
       this.integrator = integrator;
    }
    public void thrust(){}
    public void descend(){}
    @Override
    public void handleVelocity(){

    }
    @Override
    public void handleRotationAngle(){

    }
    @Override
    public void handleCollision(){

    }
}
