public class AirConditioner implements Switchable, Thermostat {
    @Override
    public void turnOn() { 
        System.out.println("AC On"); 
    }
    
    @Override
    public void adjustTemperature(int t) { 
        System.out.println("Temp set to " + t); 
    }
}