
public class EmployeeBook {
    private Employee[] employeeInformation = new Employee[10];

    public Employee[] getEmployeesInformation() {
        return employeeInformation;
    }

    public void setEmployeesInformation(Employee[] employeesInformation) {
        this.employeeInformation = employeesInformation;
    }

    public void showEmployeeBook() {
        for (Employee e : employeeInformation) {
            if (e != null) {
                System.out.println(e.toString());
            }
        }
    }

    public void calculateAverageSalary() {
        int sumSalary = 0;
        int count = 0;
        for (Employee e : employeeInformation) {
            if (e != null) {
                sumSalary += e.getSalary();
                count++;
            }
        }
        System.out.println("Cреднее значение зарплат равно " + (double) sumSalary / count);
    }

    public void getTaxValues(String type) {
        switch (type) {
            case "PROPORTIONAL":
                for (Employee e : employeeInformation) {
                    if (e != null) {
                        System.out.println(e.getSalary() * 0.13);
                    }
                }
                break;
            case "PROGRESSIVE":
                for (Employee e : employeeInformation) {
                    if (e != null && e.getSalary() <= 150) {
                        System.out.println(e.getSalary() * 0.13);
                    } else if (e != null && e.getSalary() > 150 && e.getSalary() <= 350) {
                        System.out.println(e.getSalary() * 0.17);
                    } else if (e != null && e.getSalary() > 150) {
                        System.out.println(e.getSalary() * 0.21);
                    }
                }
                break;
        }
    }

    public void indexingSalaries(int department, int index) {
        for (Employee e : employeeInformation) {
            if (e != null) {
                if (e.getDepartment() != department) {
                    continue;
                }
                e.setSalary(e.getSalary() * index + e.getSalary());
                System.out.println(e.getSalary());
            }
        }
    }

    public void searchEmployeeWithHigherSalary(int department, int salary) {
        for (Employee e : employeeInformation) {
            if (e != null && e.getDepartment() == department && e.getSalary() > salary) {
                System.out.println(e.printShortInfo() + ", порядковый номер работника - " + e.getId());
                break;
            }
        }
    }

    public void searchEmployeeWithLowerSalary(int wage, int employeeNumber) {
        int i = 0;
        int count = 0;
        while (count < employeeNumber && i < employeeInformation.length) {
            if (employeeInformation[i] == null) {
                break;
            }
            if (employeeInformation[i].getSalary() < wage) {
                System.out.println(employeeInformation[i].printShortInfo());
                count++;
            }
            i++;
            if (count == employeeNumber) break;
        }
    }

    public boolean gettingEmployeeOutOfAccounting(Employee employee) {
        for (Employee e : employeeInformation) {
            if (e == null) {
                break;
            }
            if (e.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    public boolean addEmployee(Employee employee) {
        if (employee == null) return false;
        for (int i = 0; i < employeeInformation.length; i++) {
            if (employeeInformation[i] == null) {
                employeeInformation[i] = employee;
                return true;
            }
        }
        return false;
    }

    public String getEmployeeById(int id) {
        for (Employee e : employeeInformation) {
            if (e != null && e.getId() == id) {
                System.out.println(e.printShortInfo());
            }
        }
        return "Сотрудник с таким id не существует";
    }
}
