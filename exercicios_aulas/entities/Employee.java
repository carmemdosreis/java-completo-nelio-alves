package exercicios_aulas.entities;

public class Employee {

    public String name;
    public double grossSalary;
    public double tax;
    public double salary;

    public double netSalary() { // salario liquido do funcionario
        return salary = grossSalary - tax;
    }

    public void incrimenteSalary(double percentagem) {
        salary += (grossSalary / percentagem);

    }

    public String toString() {
        return "Employee: " + name + ", $" + netSalary();
    }
}
