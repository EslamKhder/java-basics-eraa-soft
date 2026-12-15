package classes.v2;

public class EmployeeService {
    private Boolean connection;

    public EmployeeService(Boolean connection) {
        this.connection = connection;
    }

    public void showEmployee(){
        if (connection) {
            System.out.println("employee Show");
        } else  {
            System.out.println("no connection");
        }
    }

}
