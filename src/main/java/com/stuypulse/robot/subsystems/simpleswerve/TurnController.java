/********************** LAB - OOP SWERVE **********************/
/* Copyright (c) 2026 StuyPulse Robotics. All rights reserved.*/
/* This work is licensed under the terms of the MIT license.  */
/**************************************************************/
package com.stuypulse.robot.subsystems.simpleswerve;

public class TurnController {
    private double angleDegrees;

    public TurnController() {
        this.angleDegrees = 0.0;
    }

    public double getAngleDegrees() {
        return angleDegrees;
    }

    public void setAngleDegrees(double angle) {
        this.angleDegrees = angle;
    }
}
