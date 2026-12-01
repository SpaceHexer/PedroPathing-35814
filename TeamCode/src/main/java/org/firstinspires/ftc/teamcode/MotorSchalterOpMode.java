package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.TestMotor;

@TeleOp
public class MotorSchalterOpMode extends OpMode {
    TestMotor testMotor = new TestMotor();

    boolean motorAn = false;
    boolean knopfVorher = false;

    @Override
    public void init() {
        testMotor.init(hardwareMap);
    }

    @Override
    public void loop() {
        boolean knopfJetzt = gamepad1.a;

        // Flanke: jetzt gedrückt, im letzten Aufruf noch nicht
        if (knopfJetzt && !knopfVorher) {
            motorAn = !motorAn;   // umschalten
        }

        if (motorAn) {
            testMotor.setMotorSpeed(0.5);
        } else {
            testMotor.setMotorSpeed(0.0);
        }

        knopfVorher = knopfJetzt;

        telemetry.addData("Motor an", motorAn);
        telemetry.addData("Knopf vorher", knopfVorher);
    }
}
