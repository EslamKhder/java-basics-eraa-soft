package classes;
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

    public void setId(int value){ // 1 2 3
        if (value < 1){
            System.out.println("invalid id");
        } else {
            id = value;
        }
    }

    public void setName(String value){  // "asmaa"
        if (value.length() < 3) {
            System.out.println("invalid name");
        } else {
            name = value;
        }
    }

    public void setAge(float value){
        if (value >= 15 && value <= 35) {
            age = value;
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
