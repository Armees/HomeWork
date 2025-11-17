package old;

class Car extends Vehicle {
    public Car(String brand, int year, double maxSpeed) {
        super(brand, year, maxSpeed);
    }

    @Override
    public double calculateTravelTime(double distance) {
        if (maxSpeed>120) {
            return distance / maxSpeed*0.9;
        }else{
            return distance / maxSpeed;
        }
    }
}
