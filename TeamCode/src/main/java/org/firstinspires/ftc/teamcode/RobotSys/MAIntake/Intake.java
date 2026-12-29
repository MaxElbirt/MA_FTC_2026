package org.firstinspires.ftc.teamcode.RobotSys.MAIntake;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp
public class Intake extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        DcMotor IN_M = hardwareMap.dcMotor.get("Intake");

        waitForStart();

        if (isStopRequested()) return;

        try {
            while (opModeIsActive()) {
                double intakePower = gamepad1.right_trigger - gamepad1.left_trigger;
                IN_M.setPower(0.5);
            }
        } finally {
            IN_M.setPower(0);
        }
    }
}
