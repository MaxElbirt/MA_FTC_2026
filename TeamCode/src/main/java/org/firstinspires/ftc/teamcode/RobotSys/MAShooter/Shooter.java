package org.firstinspires.ftc.teamcode.RobotSys.MAShooter;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@Disabled
@TeleOp
public class Shooter extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        DcMotorEx SHM = hardwareMap.get(DcMotorEx.class, "Shooter");

        // Check the hardware name and travel limits before removing @Disabled.
        double maxPower = 0.25;
        SHM.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        waitForStart();

        if (isStopRequested()) return;

        try {
            while (opModeIsActive()) {
                double power = gamepad1.right_trigger * maxPower;
                SHM.setPower(power);

                telemetry.addData("Power", power);
                telemetry.addData("Ticks per second", SH_M.getVelocity());
                telemetry.update();
            }
        } finally {
            SHM.setPower(0);
        }
    }
}
