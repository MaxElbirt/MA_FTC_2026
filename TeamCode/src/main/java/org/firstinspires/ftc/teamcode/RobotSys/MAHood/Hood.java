package org.firstinspires.ftc.teamcode.RobotSys.MAHood;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@Disabled
@TeleOp
public class Hood extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        Servo HD_S = hardwareMap.servo.get("Hood");

        // Check the hardware name and travel limits before removing @Disabled.
        double positionA = 0.45;
        double positionB = 0.55;

        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {
            if (gamepad1.a) {
                HD_S.setPosition(positionA);
            } else if (gamepad1.b) {
                HD_S.setPosition(positionB);
            }

            telemetry.addData("Commanded position", HD_S.getPosition());
            telemetry.update();
        }
    }
}
