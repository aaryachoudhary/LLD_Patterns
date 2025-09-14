package ProxyDesignPattern;

import java.sql.SQLOutput;

public class EmployeeDaoImpl implements EmployeeDao{

    public void create(String client, EmployeeDo obj) throws Exception {
        //create a new row
        System.out.println("Created new row in the Employee table");
    }

    public void delete(String client, int employeeId) throws Exception {
        //delete a row
        System.out.println("Deleted row with employeeId:" + employeeId);
    }

    @Override
    public EmployeeDo get(String client, int employeeId) throws Exception {
        //fetch row
        System.out.println("Fetching data from DB");
        return new EmployeeDo();
    }
}
