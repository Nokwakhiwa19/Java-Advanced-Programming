package Chapter7.Encapsulation;

/**
 * @Nokwakhiwa Mazibuko
 */
public class Kettle {
    private  boolean waterBoiling = false;
    private  boolean heatSensorOn = false;
    public void switchOn(){
        if (isThereWater()){
            System.err.println("Switching off");
            accessElectricity();
            heatUpSensor();
            if(isWaterBoiling()){
                waterBoiling = true;
                switchOff();
            }
        }else {
            switchOff();
            putWater();
        }
    }

    private void heatUpSensor(){
        System.err.println("Sensor heating up");
        heatSensorOn = true;
    }
    private boolean isWaterBoiling(){
        System.err.println("water is boiling....");
        return true;
    }

    public void switchOff(){
        System.err.println("Switching off...");

    }

    public void putWater(){

    }

    private void accessElectricity(){
        System.err.println("Using Electricity");

    }

    private boolean isThereWater(){
        return true;
    }
}
