/********************** LAB - OOP SWERVE **********************/
/* Copyright (c) 2026 StuyPulse Robotics. All rights reserved.*/
/* This work is licensed under the terms of the MIT license.  */
/**************************************************************/
package com.stuypulse.robot.subsystems.simpleswerve;

public class Driver {
    private double[][] pos;
    private int currentI;

    private DriveController driveController;
    private TurnController turnController;

    public Driver() {
        this.pos =
                new double[][] {
                    {0.0, 0.0, 0.0},
                    {1.0, 0.0, 90.0},
                    {1.0, 1.0, 180.0},
                    {0.0, 1.0, 90.0}
                };

        this.currentI = 0;
        this.driveController = new DriveController();
        this.turnController = new TurnController();
    }

    public void advance() {
        if (currentI < pos.length) {
            driveController.setX(pos[currentI][0]);
            driveController.setY(pos[currentI][1]);
            turnController.setAngleDegrees(pos[currentI][2]);

            currentI++;
        }
    }
}
