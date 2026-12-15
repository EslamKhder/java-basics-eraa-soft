package classes.v2;

public class Teacher extends PublicData {

    public Teacher() {
        super(true);
        System.out.println("Teacher def con");
    }

    public Teacher(Boolean flag) {
        super(flag);
        System.out.println("Teacher con with flag " + flag);
    }

}
