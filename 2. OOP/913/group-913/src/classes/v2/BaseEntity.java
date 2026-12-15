package classes.v2;
// class
// final class
// abstract class
public abstract class BaseEntity {
    private Integer id;
    private String name;
    private Float age;

    public BaseEntity() {
        System.out.println("BaseEntity def con");
    }
    public BaseEntity(Boolean flag) {
        System.out.println("BaseEntity con with flag " + flag);
    }

    public BaseEntity(Integer id, String name, Float age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Float getAge() {
        return age;
    }

    public void setAge(Float age) {
        this.age = age;
    }
}
