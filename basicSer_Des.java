/*
==> It is a technique through which we can store the object data in a file. Storing the object data into a file is called
    Serialization on the other hand Reading the object data from a file is called De-serialization.
==> In order to perform serialization, a class must implements Serializable interfcae, predefined marker
    interface in java.io package.
==> Java.io package has also provided a predfined class called ObjectOutputStream to perform serialization i.e writing
   Object data to a file using writeObject() method.

public void writeObject(Object obj)
where as ObjectInputStream is also a predefined class available in java.io package through which we can read
the Object data from a file using readObject(). The return type of readObject() is Object.

public Object readObject()
While reading the object data from the file, if the object is not available in the file then it will throw checked execption
java.io.EOFException. (End of file Exception). It is a checked Exception.

 */

import java.io.*;
import java.util.Scanner;

class Employee implements Serializable
{
    private Integer employeeId;
    private String employeeName;
    private Double employeeSalary;
    public Employee(Integer employeeId, String employeeName, Double employeeSalary) {
        super();
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.employeeSalary = employeeSalary;
    }
    public static Employee getEmployeeObject() throws Exception, IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter Employee Id :");
        Integer id = Integer.parseInt(br.readLine());
        System.out.print("Enter Employee Name :");
        String name = br.readLine();
        System.out.print("Enter Employee Salary :");
        Double salary = Double.parseDouble(br.readLine());
        return new Employee(id, name, salary);
    }
    @Override
    public String toString() {
        return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", "+ employeeSalary+"," + employeeSalary + "]";
    }
}



public class basicSer_Des {
    public static void main(String[] args) throws IOException {
        var fout = new FileOutputStream("C:\\Users\\new\\fileio.txt");
        var oos = new ObjectOutputStream(fout);
        Scanner sc = new Scanner(System.in);
        try(fout; oos; sc)
        {
            System.out.print("How many object u want to write :");
            int noOfObj = sc.nextInt();
            for(int i=1; i<=noOfObj; i++)
            {
                Employee emp = Employee.getEmployeeObject();
                oos.writeObject(emp);
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        System.out.println("Employee data stored Successfully");
    }

}
