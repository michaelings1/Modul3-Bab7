public class Main {
    public static void main(String[] args) {

        int bulanSekarang = 4;

        SalariedEmployee salariedEmployee = new SalariedEmployee("Daniel", "135", 1, 4, 2000, 800.00);
        HourlyEmployee hourlyEmployee = new HourlyEmployee("Karlina", "234", 2, 5, 2001, 16.75, 40);
        CommissionEmployee commissionEmployee = new CommissionEmployee("Keanu", "145", 3, 2, 1999, 10000, .06);
        BasePlusCommissionEmployee basePlusCommissionEmployee = new BasePlusCommissionEmployee("Bondan", "234", 4, 6, 1998, 5000, .04, 300);
        PieceWorkerEmployee pieceWorkerEmployee = new PieceWorkerEmployee("Budi", "567", 5, 2, 2002, 5000, 100);

        System.out.println("Employees diproses secara terpisah:\n");

        System.out.printf("%s\n%s: $%,.2f\n\n", salariedEmployee, "pendapatan: ", salariedEmployee.earnings());
        System.out.printf("%s\n%s: $%,.2f\n\n", hourlyEmployee, "pendapatan: ", hourlyEmployee.earnings());
        System.out.printf("%s\n%s: $%,.2f\n\n", commissionEmployee, "pendapatan: ", commissionEmployee.earnings());
        System.out.printf("%s\n%s: $%,.2f\n\n", basePlusCommissionEmployee, "earned", basePlusCommissionEmployee.earnings());
        System.out.printf("%s\n%s: $%,.2f\n\n", pieceWorkerEmployee, "pendapatan: ", pieceWorkerEmployee.earnings());

        Employee[] employees = new Employee[5];

        employees[0] = salariedEmployee;
        employees[1] = hourlyEmployee;
        employees[2] = commissionEmployee;
        employees[3] = basePlusCommissionEmployee;
        employees[4] = pieceWorkerEmployee;

        System.out.println("Employees diproses secara polimorfisme:\n");

        for (Employee currentEmployee : employees) {
            System.out.println(currentEmployee);

            double gaji = currentEmployee.earnings();

            if (currentEmployee.getBulan() == bulanSekarang) {
                gaji += 100000;
                System.out.println("Bonus ulang tahun: 100000");
            }

            if (currentEmployee instanceof BasePlusCommissionEmployee) {
                BasePlusCommissionEmployee employee = (BasePlusCommissionEmployee) currentEmployee;
                employee.setBaseSalary(1.10 * employee.getBaseSalary());
                System.out.printf("Gaji pokok setelah dinaikkan 10%% : $%,.2f\n", employee.getBaseSalary());
            }
            System.out.printf("pendapatan: $%,.2f\n\n", gaji);
        }
        
        for (int j = 0; j < employees.length; j++) {
            System.out.printf("Employee %d = %s\n", j, employees[j].getClass().getName());
        }
    }
}