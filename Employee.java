/**
 * Represents an employee with a hire year and ID number.
 * Extends the Person class to include employment-specific details.
 * 
 * @author Jacob Antonio
 * @version 1.0
 * @since 12/7/2025
 */
public class Employee extends Person {
    private int hireYear;
    private String idNum;

    /**
     * Constructs a default Employee object with placeholder values.
     */
    public Employee() {
        super();
        hireYear = 0;
        idNum = "Onboarding";
    }

    /**
     * Constructs an Employee with a given name, hire year, and ID number.
     * 
     * @param name The employee’s name.
     * @param hireYear The year the employee was hired.
     * @param idNum The employee’s ID number.
     */
    public Employee(String name, int hireYear, String idNum) {
        super(name);
        this.hireYear = hireYear;
        this.idNum = idNum;
    }

    /**
     * Sets the hire year of the employee.
     * 
     * @param hireYear The year the employee was hired.
     */
    public void setHireYear(int hireYear) {
        this.hireYear = hireYear;
    }

    /**
     * Sets the employee’s ID number.
     * 
     * @param idNum The new ID number.
     */
    public void setidNum(String idNum) {
        this.idNum = idNum;
    }

    /**
     * Returns the hire year of the employee.
     * 
     * @return The year the employee was hired.
     */
    public int getHireYear() {
        return hireYear;
    }

    /**
     * Returns the employee’s ID number.
     * 
     * @return The ID number.
     */
    public String getidNum() {
        return idNum;
    }

    /**
     * Compares this employee to another object for equality based on ID number.
     * 
     * @param o The object to compare with.
     * @return true if both employees have the same ID number, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        boolean isEqual = false;
        if (o != null && getClass() == o.getClass()) {
            Employee copy = (Employee) o;
            if (idNum.equalsIgnoreCase(copy.idNum))
                isEqual = true;
        }
        return isEqual;
    }

    /**
     * Calculates the number of years the employee has worked.
     * 
     * @return The number of years of service.
     */
    public int getServiceYears() {
        return CURRENT_YEAR - hireYear;
    }

    /**
     * Returns a string representation of the employee, including ID, hire year, and service years.
     * 
     * @return A string containing employee details.
     */
    @Override
    public String toString() {
        return super.toString() + "\nID Number: " + idNum +
            "\nYear Hired: " + hireYear + " Years of Service: " + getServiceYears();
    }
}
