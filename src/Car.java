public class Car {
    float currentSpeed;

    Car(float currentSpeed) {
        this.currentSpeed = currentSpeed;
    }

    void accelerate() {
        System.out.println("Car accelerate by default: +10 km/h");
        currentSpeed += 10;
        System.out.println("Current speed: " + currentSpeed + " km/h");
    }

    void accelerate(float speed) {
        System.out.println("Car accelerate by " + speed + " km/h");
        currentSpeed += speed;
        System.out.println("Current speed: " + currentSpeed + " km/h");
    }

    void accelerate(int speed, int seconds) {
        float increase = speed * seconds;
        System.out.println("Car accelerate by " + increase + " km/h (speed x time)");
        currentSpeed += increase;
        System.out.println("Current speed: " + currentSpeed + " km/h");
    }
}
