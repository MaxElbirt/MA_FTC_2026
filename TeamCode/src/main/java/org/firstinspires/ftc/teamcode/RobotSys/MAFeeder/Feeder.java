package org.firstinspires.ftc.teamcode.RobotSys.MAFeeder;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@Disabled
@TeleOp
public class Feeder extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        DcMotor FD_M = hardwareMap.dcMotor.get("Feeder");

        // Check the hardware name and travel limits before removing @Disabled.
        double maxPower = 0.25;
        FD_M.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        waitForStart();

        if (isStopRequested()) return;

        try {
            while (opModeIsActive()) {
                double power = (gamepad1.right_trigger - gamepad1.left_trigger) * maxPower;
                FD_M.setPower(power);

                telemetry.addData("Power", power);
                telemetry.addData("Encoder", FD_M.getCurrentPosition());
                telemetry.update();
            }
        } finally {
            FD_M.setPower(0);
        }
    }
}
