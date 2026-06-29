public class Employee {

    private String fullName;
    private int department;
    private int salary;
    private int id;
    private static int fieldId = 1;

    public Employee(String fullName, int department, int salary) {
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
        this.id = fieldId++;
    }

    public String getFullName() {
        return fullName;
    }

    public int getDepartment() {
        return department;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return salary == ((Employee) o).salary;
    }

    @Override
    public String toString() {
        return "Полное имя - " + this.fullName + ", отдел - " + this.department + ", зарплата - " + salary;
    }

    public String printShortInfo() {
        return "Полное имя - " + this.fullName + ", зарплата - " + salary;
    }
}
