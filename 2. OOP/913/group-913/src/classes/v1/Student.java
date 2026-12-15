package classes.v1;
// class start upper Student
// class start upper StudentSchool
// class start upper PrivateStudentSchool
// idStudent  idStudentSchool
// print()  printStudent() printStudentSchool()

// public   private   protected  .....
public class Student {
    private Integer id;
    private String name;
    private Float age;

    public void setId(int id){ // 5
        if (id < 1){
            System.out.println("invalid id");
        } else {
            this.id = id;
        }
    }

    public void setName(String name){  // "asmaa"
        if (name.length() < 3) {
            System.out.println("invalid name");
        } else {
            this.name = name;
        }
    }

    public void setAge(float age){
        if (age >= 15 && age <= 35) {
            this.age = age;
            return;
        }

        System.out.println("invalid age");
    }

    public int getId(){
       return id;
    }
    public String getName(){
       return name;
    }
    public float getAge(){
       return age;
    }

    public void print(){

        if (id == null && name == null && age == null) {
            System.out.println("no data found");
            return;
        }
        System.out.println("i am Student");
        System.out.println("ID: " + id);
        System.out.println("name: " + name);
        System.out.println("age: " + age);
    }

}
