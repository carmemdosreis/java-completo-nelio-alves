package exercicios_aulas;

import exercicios_aulas.entities.Employee;
import java.util.Scanner;
import java.util.Locale;

public class Exercicio2Aula77 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Employee employee = new Employee();

        System.out.println("Name: ");
        employee.name = sc.nextLine();

        System.out.println("Gross Salary: ");
        employee.grossSalary = sc.nextDouble();

        System.out.println("Tax: ");
        employee.tax = sc.nextDouble();

        System.out.println(employee);

        System.out.println("Which percentage to increase salary?");
        employee.incrimenteSalary(sc.nextDouble());

        System.out.printf(employee.name + ", $ " + employee.salary);

    }

}
