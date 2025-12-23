public class AutoMobileBike {
    private String name;
    private boolean isOn = false;
    private boolean isOff = true;
    private double acceleration = 0.0;
    private double initialSpeed = 0.0;
    private int gear = 0;

    public void setName(String name) {
        if (this.name == null) {
            this.name = name;
        }
    }
    public void setAcceleration(double initialAcceleration){
            if(isOn ==  true && initialAcceleration > 0 && initialAcceleration <= 50 && gear > 0 && gear < 5){
                acceleration = initialAcceleration;
            }

    }
    public void setGear(int initialGear){
        if(isOn ==  true && initialGear >= 1 && initialGear < 5){
            gear = initialGear;
        }

    }
    public double getAcceleration(){
        return acceleration;
    }
    public void setSpeed(double speed){
        if(isOn ==  true && speed > 0 && speed <= 50 && gear > 0 && gear < 5){
            initialSpeed = speed;
        }

    }
    public String getName() {
        return this.name;
    }
    public void isOn() {
        isOn = true;
    }
    public void isOff() {
        isOff = false;
    }
    public boolean getIsOn() {
        return isOn;
    }
    public boolean getIsOff() {
        return isOff;
    }

    public void increaseAcceleration(){
        if(isOn == true && gear == 1 && initialSpeed >= 0 && initialSpeed < 20) {

            initialSpeed++;
        }
    }
    public double getIncreaseAcceleration(){

            return initialSpeed;
        }
    public double getDecreaseAcceleration(){

        return initialSpeed;
    }
    public void decreaseAcceleration(){
        if(isOn == true && gear == 1 && initialSpeed > 0 && initialSpeed <= 20){
            initialSpeed--;
        }
    }
    public void increaseAccelerationByTwo(){
        if(isOn == true && gear == 2 && initialSpeed >= 21 && initialSpeed < 29) {

            initialSpeed = initialSpeed + 2;
        }
    }
    public double getIncreaseAccelerationByTwo(){

        return initialSpeed;
    }

    public void decreaseAccelerationByTwo() {
        if(isOn == true && gear == 1 && initialSpeed > 23 && initialSpeed <=30){
            initialSpeed = initialSpeed - 2;
        }

    }
    public double getDecreaseAccelerationByTwo(){

        return initialSpeed;
    }
    public void increaseAccelerationByThree() {
        if(isOn == true && gear == 3 && initialSpeed >= 31 && initialSpeed <=37){
            initialSpeed = initialSpeed + 3;
        }

    }
    public double getIncreaseAccelerationByThree(){

        return initialSpeed;
    }
    public void decreaseAccelerationByThree() {
        if(isOn == true && gear == 3 && initialSpeed > 34 && initialSpeed <=40){
            initialSpeed = initialSpeed - 3;
        }

    }
    public double getDecreaseAccelerationByThree(){

        return initialSpeed;
    }
    public void increaseAccelerationByFour() {
        if(isOn == true && gear == 4 && initialSpeed >= 41 && initialSpeed <=44){
            initialSpeed = initialSpeed + 4;
        }

    }
    public double getIncreaseAccelerationByFour(){

        return initialSpeed;
    }
    public void decreaseAccelerationByFour() {
        if(isOn == true && gear == 4 && initialSpeed > 45 && initialSpeed <=48){
            initialSpeed = initialSpeed - 4;
        }
    }
    public double getDecreaseAccelerationByFour(){
        return initialSpeed;
    }

}
