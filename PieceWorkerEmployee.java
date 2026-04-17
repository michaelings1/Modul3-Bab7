public class PieceWorkerEmployee extends Employee {
    private double wagePerItem;
    private int jumlahBarang;

    public PieceWorkerEmployee(String name, String noKTP, int tanggal, int bulan, int tahun, double wagePerItem, int jumlahBarang) {
        super(name, noKTP, tanggal, bulan, tahun);
        this.wagePerItem = wagePerItem;
        this.jumlahBarang = jumlahBarang;
    }

    public double getWagePerItem() {
        return wagePerItem;
    }

    public int getJumlahBarang() {
        return jumlahBarang;
    }

    public double earnings() {
        return wagePerItem * jumlahBarang;
    }

    public String toString() {
        return String.format("Piece Worker Employee: " + super.toString() + "\nUpah per barang: " + wagePerItem + "\nJumlah barang: " + jumlahBarang);
    }
}