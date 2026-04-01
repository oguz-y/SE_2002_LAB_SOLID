public class HomeAutomation {
    
    public void turnOnDevice(Switchable device) {
        device.turnOn();
    }

    public void setDeviceTemperature(Thermostat device, int temp) {
        device.adjustTemperature(temp);
    }
}