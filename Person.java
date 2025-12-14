
/**
 * Write a description of class Person here.
 *
 * @author Jacob Antonio 
 * @version 1.0
 * @since 12/7/2025
 */
public class Person
{
    private String name;
    public static final int CURRENT_YEAR = 2025;
    public Person() {
        name = "No name yet";
    }
    public Person(String name) {
        this.name = name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public String toString() {
        String output = "Name: " + name;
        return name;
    }
}