abstract class Robot {
    private String batteryId;
    protected double chargeLevel;

    public Robot(String batteryId, double chargeLevel) {
        this.batteryId = batteryId;
        this.chargeLevel = chargeLevel;
    }

    public String getBatteryId() {
        return batteryId;
    }

    public void reportStatus() {
        System.out.println("Robot " + batteryId + " Charge: " + chargeLevel + "%");
    }

    public abstract void performTask();
}

class DroneRobot extends Robot {
    public DroneRobot(String id, double charge) {
        super(id, charge);
    }

    public void performTask() {
        if (chargeLevel < 15) {
            System.out.println("Low battery!");
            return;
        }
        chargeLevel -= 15;
    }
}

class GroundRobot extends Robot {
    public GroundRobot(String id, double charge) {
        super(id, charge);
    }

    public void performTask() {
        if (chargeLevel < 5) {
            System.out.println("Low battery!");
            return;
        }
        System.out.println("Performing surface check...");
        chargeLevel -= 5;
    }
}

public class Main2 {
    public static void main(String[] args) {
        Robot[] fleet = {
            new DroneRobot("D-1", 20),
            new GroundRobot("G-5", 10),
            new DroneRobot("D-2", 10)
        };

        for (Robot r : fleet) {
            r.performTask();
            r.reportStatus();
        }
    }
}