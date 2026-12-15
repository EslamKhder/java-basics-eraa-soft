package classes.v2;

public class PublicData extends BaseEntity {

    private Double salary;

    public PublicData() {
        System.out.println("PublicData def con");
    }

    public PublicData(Boolean flag) {
        super(flag);
        System.out.println("PublicData con with flag " + flag);
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }
}
