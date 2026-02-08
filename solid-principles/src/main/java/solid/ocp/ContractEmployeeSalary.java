package solid.ocp;

public class ContractEmployeeSalary implements SalaryCalculator {
    @Override
    public double calculateSalary(double baseSalary) {
        return baseSalary * 1.1;
    }
}
