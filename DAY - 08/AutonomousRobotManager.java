abstract class RobotModule {

    private final String moduleID;

    // Constructor
    RobotModule(String moduleID) {
        this.moduleID = moduleID;
    }

    // Common initialization method
    public void initialize() {
        System.out.println("Initializing Module: " + moduleID);
    }

    // Common module identification method
    public final void displayModuleID() {
        System.out.println("Module ID: " + moduleID);
    }

    // Abstract method
    abstract void executeOperation();
}

// Navigation Module
class NavigationModule extends RobotModule {

    NavigationModule(String moduleID) {
        super(moduleID);
    }

    @Override
    void executeOperation() {
        System.out.println("Navigation Module: Calculating the robot's path...");
        System.out.println("Robot is navigating to the destination.");
    }
}

// Object Detection Module
class ObjectDetectionModule extends RobotModule {

    ObjectDetectionModule(String moduleID) {
        super(moduleID);
    }

    @Override
    void executeOperation() {
        System.out.println("Object Detection Module: Scanning surroundings...");
        System.out.println("Objects detected successfully.");
    }
}

// Obstacle Avoidance Module
class ObstacleAvoidanceModule extends RobotModule {

    ObstacleAvoidanceModule(String moduleID) {
        super(moduleID);
    }

    @Override
    void executeOperation() {
        System.out.println("Obstacle Avoidance Module: Checking for obstacles...");
        System.out.println("Obstacles avoided successfully.");
    }
}

// Main Class
public class AutonomousRobotManager {

    public static void main(String[] args) {

        RobotModule navigation =
            new NavigationModule("NAV101");

        RobotModule detection =
            new ObjectDetectionModule("OBJ102");

        RobotModule avoidance =
            new ObstacleAvoidanceModule("OBS103");

        System.out.println("===== AUTONOMOUS ROBOT CONTROL SYSTEM =====");

        System.out.println("\n--- NAVIGATION MODULE ---");
        navigation.initialize();
        navigation.displayModuleID();
        navigation.executeOperation();

        System.out.println("\n--- OBJECT DETECTION MODULE ---");
        detection.initialize();
        detection.displayModuleID();
        detection.executeOperation();

        System.out.println("\n--- OBSTACLE AVOIDANCE MODULE ---");
        avoidance.initialize();
        avoidance.displayModuleID();
        avoidance.executeOperation();
    }
}
