package frc.robot.Climb.constants;

import frc.demacia.utils.motors.TalonFXConfig;
import frc.demacia.utils.motors.BaseMotorConfig.Canbus;
import frc.demacia.utils.sensors.LimitSwitchConfig;

public class ClimbConstants {
    public static final Canbus CANBUS = Canbus.Rio;
    public static final double GEAR_RATIO = 20;
    public static final double DIAMATER = 0.032;
    public static final double Kp = 40.0;
    public static final double Ki = 0.0;
    public static final double Kd = 0.0;
    public static final double Ks = 0.10692;
    public static final double Kv = 23.55420;
    public static final double Ka = 0.06242;
    public static final double Kg = 0.00028;
    public static final double Kcos = 0.0;
    public static final double Kv2 = 0.0;
    public static final double MAX_CURRENT = 10;
    public static final double STALL_CURRENT = 8;
    public static final double STALL_CONFIRM_TIME = 0.3;
    public static final double STALL_VELOCITY = 0.05;

    public static final int BOTTOM_LEFT_LIMIT_SWITCH_CHANNEL = 4;
    public static final String BOTTOM_LEFT_LIMIT_SWITCH_NAME = "Bottom Left Limit Switch";

    public static final int TOP_LEFT_LIMIT_SWITCH_CHANNEL = 5;
    public static final String TOP_LEFT_LIMIT_SWITCH_NAME = "Top Left Limit Switch";

    public static final int TOP_RIGHT_LIMIT_SWITCH_CHANNEL = 1;
    public static final String TOP_RIGHT_LIMIT_SWITCH_NAME = "Top Right Limit Switch";

    public static final int BOTTOM_RIGHT_LIMIT_SWITCH_CHANNEL = 1;
    public static final String BOTTOM_RIGHT_LIMIT_SWITCH_NAME = "Bottom Right Limit Switch";

    public static final int LEFT_MOTOR_ID = 60;
    public static final String LEFT_MOTOR_NAME = "Left Motor";
    
    public static final int RIGHT_MOTOR_ID = 0;
    public static final String RIGHT_MOTOR_NAME = "Right Motor";

    public static final TalonFXConfig LEFT_MOTOR_CONFIG = new TalonFXConfig(LEFT_MOTOR_NAME, LEFT_MOTOR_ID, CANBUS)
    .withPID(Kp, Ki, Kd, Ks, Kv, Ka, Kg, Kcos, Kv2)
    .withMeterMotor(GEAR_RATIO, DIAMATER)
    .withCurrent(MAX_CURRENT)
    .withDetectStall(STALL_CURRENT, STALL_VELOCITY, STALL_CONFIRM_TIME)
    .withInvert(true);

    public static final TalonFXConfig RIGHT_MOTOR_CONFIG = new TalonFXConfig(RIGHT_MOTOR_NAME, RIGHT_MOTOR_ID, CANBUS)
    .withPID(Kp, Ki, Kd, Ks, Kv, Ka, Kg, Kcos, Kv2)
    .withMeterMotor(GEAR_RATIO, DIAMATER)
    .withCurrent(10);


    public static final LimitSwitchConfig BOTTOM_LEFT_SWITCH_CONFIG = new LimitSwitchConfig(BOTTOM_LEFT_LIMIT_SWITCH_NAME, BOTTOM_LEFT_LIMIT_SWITCH_CHANNEL).withInvert(true);
    public static final LimitSwitchConfig TOP_LEFT_SWITCH_CONFIG = new LimitSwitchConfig(TOP_LEFT_LIMIT_SWITCH_NAME, TOP_LEFT_LIMIT_SWITCH_CHANNEL).withInvert(true);
    public static final LimitSwitchConfig TOP_RIGHT_SWITCH_CONFIG = new LimitSwitchConfig(TOP_RIGHT_LIMIT_SWITCH_NAME, TOP_RIGHT_LIMIT_SWITCH_CHANNEL).withInvert(true);
    public static final LimitSwitchConfig BOTTOM_RIGHT_SWITCH_CONFIG = new LimitSwitchConfig(BOTTOM_RIGHT_LIMIT_SWITCH_NAME, BOTTOM_RIGHT_LIMIT_SWITCH_CHANNEL).withInvert(true);
    

    public static final double OPEN_POSITION = 0.36;
    public static final double CLOSED_POSITION = 0.0;
    public static final double BALANCE_FACTOR = 0.0;
    public static final double MAX_BALANCE_CORRECTION = 0.0;
    public static final double DRIVE_TIME = 0.0;
    public static final double DRIVE_SPEED = 0.0;
    public static final double POSITION_TOLERANCE = 0.0;
    public static final double BALANCE_TOLERANCE = Math.toRadians(10);
    public static final double ARM_SEPERATION = 0.612;
    public static final double TIME_TO_OPEN = 1.2;

    public static enum ClimbState {
        IDLE,
        PREPARE_TO_CLIMB,
        CLIMBING,
        GET_OFF_CLIMB,
        CLOSED,
        POSITION_TESTING,
        DUTY_TESTING,
        OPENING_TEST,
        CLOSING_TEST
    }

}
