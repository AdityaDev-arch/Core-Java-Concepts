public class SmartDevice {
    String deviceType;
    int batteryLevel;

    SmartDevice(String deviceType, int batteryLevel){
        this.deviceType = deviceType;
        this.batteryLevel = batteryLevel;
    }

    void checkStatus()
    {
        System.out.println("Device:" + deviceType +"," + "Battery:"+batteryLevel);
    }

    public static void main(String[] args) {
        SmartDevice device = new SmartDevice("Samsung",90);
        device.checkStatus();
    }
}
