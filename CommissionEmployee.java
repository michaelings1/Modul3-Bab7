public class CommissionEmployee extends Employee {
    private double grossSales;     
    private double commissionRate;  

    public CommissionEmployee(String name, String noKTP, int tanggal, int bulan, int tahun, double sales, double rate){
        super(name, noKTP, tanggal, bulan, tahun);
        setGrossSales(sales);
        setCommissionRate(rate);
    }

    public void setGrossSales(double sales){
        grossSales = sales;
    }

    public double getGrossSales(){
        return grossSales;
    }

    public void setCommissionRate(double rate){
        commissionRate = rate;
    }

    public double getCommissionRate(){
        return commissionRate;
    }

    public double earnings(){
        return getCommissionRate() * getGrossSales();
    }

    public String toString(){
        return String.format("Commision employee: " + super.toString() + "\ngross sales: " + getGrossSales() + "\ncommission rate: " + getCommissionRate());
    }
}