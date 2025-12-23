import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AutoMobileBikeTest {
    @Test
    public void testThatBikeIsOn() {

        AutoMobileBike auto =  new AutoMobileBike();
        auto.isOn();
        auto.getName();
        assertTrue(auto.getIsOn());
        //assertEquals("Auto Mobile Bike", auto.getName());

    }
    @Test
    public void testThatBikeIsOon(){
        AutoMobileBike auto =  new AutoMobileBike();
        auto.isOn();
        auto.setAcceleration(15.0);

        auto.setGear(1);
        //assertTrue(auto.getIsOn());
        assertEquals(16, auto.getAcceleration());
    }
    @Test
    public void testThatCanAccelerateByOne(){
        AutoMobileBike auto =  new AutoMobileBike();
        auto.isOn();
        auto.setSpeed(15.0);
        auto.setGear(1);
        auto.increaseAcceleration();
        assertEquals(16,auto.getIncreaseAcceleration());

    }
    @Test
    public void testThatCanAccelerateByTwo(){
        AutoMobileBike auto =  new AutoMobileBike();
        auto.isOn();
        auto.setSpeed(27.0);
        auto.setGear(2);
        auto.increaseAccelerationByTwo();
        assertEquals(24,auto.getIncreaseAccelerationByTwo());
    }
    @Test
    public void testThatCanDeccelerateByTwo(){
        AutoMobileBike auto =  new AutoMobileBike();
        auto.isOn();
        auto.setSpeed(27.0);
        auto.setGear(2);
        auto.decreaseAccelerationByTwo();
        assertEquals(25,auto.getDecreaseAccelerationByTwo());
    }
    @Test
    public void testThatCanTurnItOff(){
        AutoMobileBike auto =  new AutoMobileBike();
        auto.isOn();
        auto.setSpeed(5.0);
        auto.setGear(1);
        auto.getIsOff();
        assertTrue(auto.getIsOff());

    }
    @Test
    public void testThatCanTurnItOnAndMoveTheGearFromOneToThree(){
        AutoMobileBike auto =  new AutoMobileBike();
        auto.isOn();
        auto.setSpeed(10.0);
        auto.setGear(1);
        auto.increaseAccelerationByThree();
        auto.setGear(3);
        assertEquals(33,auto.getIncreaseAccelerationByThree());
    }
    @Test
    public void testThatCanDecelerateFromGearThreeToTwo(){
        AutoMobileBike auto =  new AutoMobileBike();
        auto.isOn();
        auto.setSpeed(35.0);
        auto.setGear(3);
        auto.decreaseAccelerationByFour();
        auto.setGear(2);
        assertEquals(30,auto.getDecreaseAcceleration());


    }


}