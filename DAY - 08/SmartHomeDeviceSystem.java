abstract class HomeDevice
{
    private final int deviceID;

    HomeDevice(int deviceID)
    {
        this.deviceID = deviceID;
    }

    // Common method to switch ON
    abstract void switchOn();

    // Common method to switch OFF
    void switchOff()
    {
        System.out.println("Device " + deviceID + " is switched OFF.");
    }

    // Common device identification method
    void displayDeviceID()
    {
        System.out.println("Device ID: " + deviceID);
    }
}

// Light class
class SmartLight extends HomeDevice
{
    SmartLight(int deviceID)
    {
        super(deviceID);
    }

    @Override
    void switchOn()
    {
        System.out.println("Light is switched ON. Brightness is set to 100%.");
    }
}

// Fan class
class SmartFan extends HomeDevice
{
    SmartFan(int deviceID)
    {
        super(deviceID);
    }

    @Override
    void switchOn()
    {
        System.out.println("Fan is switched ON. Fan starts rotating.");
    }
}

// Air Conditioner class
class SmartAC extends HomeDevice
{
    SmartAC(int deviceID)
    {
        super(deviceID);
    }

    @Override
    void switchOn()
    {
        System.out.println("Air Conditioner is switched ON. Temperature is set to 24°C.");
    }
}

// Main class
public class SmartHomeDeviceSystem
{
    public static void main(String[] args)
    {
        HomeDevice light = new SmartLight(101);
        HomeDevice fan = new SmartFan(102);
        HomeDevice ac = new SmartAC(103);

        System.out.println("----- SMART LIGHT -----");
        light.displayDeviceID();
        light.switchOn();
        light.switchOff();

        System.out.println();

        System.out.println("----- SMART FAN -----");
        fan.displayDeviceID();
        fan.switchOn();
        fan.switchOff();

        System.out.println();

        System.out.println("----- SMART AIR CONDITIONER -----");
        ac.displayDeviceID();
        ac.switchOn();
        ac.switchOff();
    }
}
