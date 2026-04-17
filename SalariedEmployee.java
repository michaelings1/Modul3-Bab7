public class SalariedEmployee extends Employee {
    private double weeklySalary;

    public SalariedEmployee(String name, String noKTP, int tanggal, int bulan, int tahun, double salary) {
        super(name, noKTP, tanggal, bulan, tahun);
        setWeeklySalary(salary);
    }

    public void setWeeklySalary(double salary) {
        weeklySalary = salary;
    }

    public double getWeeklySalary() {
        return weeklySalary;
    }

    public double earnings() {
        return getWeeklySalary();
    }

    public String toString() {
        return String.format("Salaried employee: " + super.toString() + "\nweekly salary: " + getWeeklySalary());
    }
}