package classes.v1;

public class Teacher {
    private int id  = 1;
    private String name = "ahmed";
    private float age = 10;

    private boolean connection = false;

    public Teacher() {
        openConnection();
    }

    private void openConnection(){
        connection = true;
    }

    public void printData(){
        if (connection == false) {
            System.out.println("no connection found with DB");
            return;
        }

        System.out.println("i am Teacher");
        System.out.println("ID: " + id);
        System.out.println("name: " + name);
        System.out.println("age: " + age);
    }



}
