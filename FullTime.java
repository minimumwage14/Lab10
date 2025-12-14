
/**
 * Write a description of class FullTIme here.
 *
 * @author Jacob Antonio 
 * @version 1.0
 * @since 12/7/2025
 */
public class FullTime extends Employee
{
    private double salary;
    public FullTime() {
        super();
        salary = 0;
    }
    public FullTime(String name, int hireYear, String idNum, double salary) {
        super(name, hireYear, idNum);
        this.salary = salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public double getSalary() {
        return salary;
    }
    public String toString() {
        return super.toString() + "\nSalary: " + String.format("$%,.2f", salary);
    }
}