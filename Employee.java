public abstract class Employee {
    private String name;
    private String noKTP;
    private int tanggal, bulan, tahun;

    public Employee(String name, String noKTP, int tanggal, int bulan, int tahun){
        this.name = name;
        this.noKTP = noKTP;
        this.tanggal = tanggal;
        this.bulan = bulan;
        this.tahun = tahun;
    }

    public String getName(){
        return name;
    }

    public String getNoKTP(){
        return noKTP;
    }

    public int getBulan(){
        return bulan;
    }

    public void setTanggal(int tanggal){
        this.tanggal = tanggal;
    }

    public void setBulan(int bulan){
        this.bulan = bulan;
    }

    public void setTahun(int tahun){
        this.tahun = tahun;
    }

    public String toString(){
        return String.format("%s \nNo. KTP : %s \nTanggal Lahir: %d-%d-%d", getName(), getNoKTP(), tanggal, bulan, tahun);
    }

    public abstract double earnings(); 
}