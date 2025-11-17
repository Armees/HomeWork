package old;

class Vehicle {
    String brand;
    int year;
    double maxSpeed;

    public Vehicle(String brand, int year, double maxSpeed) {
        this.brand = brand;
        this.year = year;
        this.maxSpeed = maxSpeed;
    }

    public double calculateTravelTime(double distance) {
        return distance / maxSpeed;
    }

    static class Student extends Man {
        int yearOfStudy;

        public Student() {
            this.yearOfStudy = 1;
        }

        public Student(String name, int age, boolean male, float weight, int yearOfStudy) {
            super(name, age, male, weight);
            this.yearOfStudy = yearOfStudy;
        }

        public void setYearOfStudy(int yearOfStudy) {
            this.yearOfStudy = yearOfStudy;
        }

        public void IncreaseYearOfStudy() {
            this.yearOfStudy++;
        }

        public void IncreaseYearOfStudy(int a) {
            this.yearOfStudy+=a;
        }

        @Override
        public String toString() {
            String male1;
            if(male){
                male1 = "female";
            }else{
                male1 = "male";
            }
            return name+":"+age+"/"+male1+ "("+weight+")" +yearOfStudy;
        }

        @Override
        public Student myClone() {
            return new Student(this.name, this.age, this.male, this.weight, this.yearOfStudy);
        }
    }
}
