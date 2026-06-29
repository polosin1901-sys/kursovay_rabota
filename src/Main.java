//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee employee1 = new Employee("Борисов Борис Борисыч", 2, 345);
        Employee employee2 = new Employee("Васильев Борис Васильевич", 1, 220);
        Employee employee3 = new Employee("Сидоров Борис Борисыч", 3, 260);
        Employee employee4 = new Employee("Петров Борис Борисыч", 2, 270);
        Employee employee5 = new Employee("Петров Юрий Борисыч", 1, 237);
        Employee employee6 = new Employee("Петров Олег Борисыч", 5, 298);
        Employee employee7 = new Employee("Петров Борис Борисыч", 4, 305);
        Employee employee8 = new Employee("Петров Геннадий Борисыч", 4, 305);
        Employee employee9 = new Employee("Петров Виктор Борисыч", 4, 305);
        Employee employee10 = new Employee("Яковлев Борис Борисыч", 4, 305);


        EmployeeBook employeeBook = new EmployeeBook();
        employeeBook.addEmployee(employee1);
        employeeBook.addEmployee(employee2);
        employeeBook.addEmployee(employee3);
        employeeBook.addEmployee(employee4);
        employeeBook.addEmployee(employee5);
        employeeBook.addEmployee(employee6);
        employeeBook.addEmployee(employee7);
        employeeBook.addEmployee(employee8);
        employeeBook.addEmployee(employee9);
        employeeBook.addEmployee(employee10);
        employeeBook.showEmployeeBook();

        System.out.println("- - - - - - -");
        System.out.println(employeeBook.addEmployee(employee1));
        employeeBook.showEmployeeBook();
        System.out.println("- - - - - - -");

        employeeBook.calculateAverageSalary();

        employeeBook.getTaxValues("PROPORTIONAL");

        employeeBook.getTaxValues("PROGRESSIVE");

        employeeBook.indexingSalaries(2, 2);

        employeeBook.searchEmployeeWithHigherSalary(5, 180);

        employeeBook.searchEmployeeWithLowerSalary(450, 2);

        System.out.println(employeeBook.gettingEmployeeOutOfAccounting(employee6));

        employeeBook.getEmployeeById(4);
    }
}