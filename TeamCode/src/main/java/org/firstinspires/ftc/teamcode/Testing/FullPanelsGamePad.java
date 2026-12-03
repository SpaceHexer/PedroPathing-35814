package org.firstinspires.ftc.teamcode.Testing;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.gamepad.GamepadManager;
import com.bylazar.gamepad.PanelsGamepad;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;

@Configurable
@TeleOp(name = "Test Gamepad", group = "Dev")
public class FullPanelsGamePad extends OpMode {
    private final GamepadManager gamepadManager1 = PanelsGamepad.INSTANCE.getFirstManager();
    private final GamepadManager gamepadManager2 = PanelsGamepad.INSTANCE.getSecondManager();
    private final TelemetryManager panelsTelemetry =
                PanelsTelemetry.INSTANCE.getTelemetry();


        @Override
    public void init() {

    }

    @Override
    public void loop() {

        // Gamepads auslesen
        Gamepad g1 = gamepadManager1.asCombinedFTCGamepad(gamepad1);
        Gamepad g2 = gamepadManager2.asCombinedFTCGamepad(gamepad2);

        // Buttons
        panelsTelemetry.addData("==== Buttons ====", "");

        panelsTelemetry.addData("A", g1.a);
        panelsTelemetry.addData("B", g1.b);
        panelsTelemetry.addData("X", g1.x);
        panelsTelemetry.addData("Y", g1.y);

        panelsTelemetry.addData("DPad Up", g1.dpad_up);
        panelsTelemetry.addData("DPad Down", g1.dpad_down);
        panelsTelemetry.addData("DPad Left", g1.dpad_left);
        panelsTelemetry.addData("DPad Right", g1.dpad_right);

        panelsTelemetry.addData("Left Bumper", g1.left_bumper);
        panelsTelemetry.addData("Right Bumper", g1.right_bumper);

        panelsTelemetry.addData("Left Trigger", g1.left_trigger);
        panelsTelemetry.addData("Right Trigger", g1.right_trigger);

        panelsTelemetry.addData("Options", g1.options);
        panelsTelemetry.addData("Back", g1.back);
        panelsTelemetry.addData("Guide", g1.guide);
        panelsTelemetry.addData("Touchpad", g1.touchpad);

        panelsTelemetry.addData("Left Stick Button", g1.left_stick_button);
        panelsTelemetry.addData("Right Stick Button", g1.right_stick_button);

        // Joysticks
        panelsTelemetry.addData("==== Sticks ====", "");

        panelsTelemetry.addData("Left Stick X", g1.left_stick_x);
        panelsTelemetry.addData("Left Stick Y", g1.left_stick_y);
        panelsTelemetry.addData("Right Stick X", g1.right_stick_x);
        panelsTelemetry.addData("Right Stick Y", g1.right_stick_y);

        // Telemetry aktualisieren
        panelsTelemetry.update(telemetry);
    }
}
