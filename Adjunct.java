
/**
 * Write a description of class Adjunct here.
 *
 * @author Jacob Antonio 
 * @version 1.0
 * @since 12/7/2025
 */
public class Adjunct extends Employee
{
    private double hours, hrRate;
    public Adjunct() {
        super();
        hours = 0;
        hrRate = 0;
    }
    public Adjunct(String name, int hireYear, String idNum, double hours, double hrRate) {
        super(name, hireYear, idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }
    public void setHours(double hours) {
        this.hours = hours;
    }
    public void setHrRate(double hrRate) {
        this.hrRate = hrRate;
    }
    public double getHours() {
        return hours;
    }
    public double getHrRate() {
        return hrRate;
    }
    public double getSalary() {
        return hours * hrRate;
    }
    public String toString() {
        return super.toString() + "\nHours: " + hours +
        "Hourly Rate: " + String.format("$%,.2f", hrRate) +
        "Salary: " + String.format("$%,.2f", getSalary());
    }
}