package old;

class Aspirant extends Student {
    public Aspirant() {
        super();
    }

    public Aspirant(String firstName, String lastName, String group, double averageMark) {
        super(firstName, lastName, group, averageMark);
    }

    @Override
    public int getScholarship() {
        if (super.averageMark == 5.0) {
            return 2500;
        } else {
            return 2200;
        }
    }
}
