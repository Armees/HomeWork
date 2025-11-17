package old;

class Student {
    private String firstName;
    private String lastName;
    private String group;
    double averageMark;

    public Student() {
    }

    public Student(String firstName, String lastName, String group, double averageMark) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.group = group;
        this.averageMark = averageMark;
    }

    public int getScholarship() {
        if (averageMark == 5.0) {
            return 2000;
        } else {
            return 1900;
        }
    }
}