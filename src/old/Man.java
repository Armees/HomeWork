package old;

public class Man {
    String name;
    int age;
    boolean male;
    float weight;

    public Man(){
        this.name = "Ivan";
        this.age = 18;
        this.male = false;
        this.weight = 60;
    }

    public Man(String name, int age, boolean male, float weight) {
        this.name = name;
        this.age = age;
        this.male = male;
        this.weight = weight;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        String male1;
        if(male){
            male1 = "female";
        }else{
            male1 = "male";
        }
        return name+":"+age+"/"+male1+ "("+weight+")";
    }

    public Man myClone(){
        return new Man(this.name, this.age, this.male, this.weight);
    }
}
