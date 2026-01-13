package university;

/**
 * Base class for all university employees.
 */
public abstract class Employee {

    private String ssn;
    private String name;
    private String email;

    public Employee(String ssn, String name, String email) {
        if (ssn == null || ssn.isEmpty()) throw new IllegalArgumentException("ssn required");
        this.ssn = ssn;
        this.name = name;
        this.email = email;
    }

    public String getSsn() {
        return ssn;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return String.format("Employee{name='%s', ssn='%s', email='%s'}", name, ssn, email);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee e = (Employee) o;
        return ssn.equals(e.ssn);
    }

    @Override
    public int hashCode() {
        return ssn.hashCode();
    }
}
