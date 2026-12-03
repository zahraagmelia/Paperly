
package model;

import java.time.LocalDate;

public class Transaction {

    private int idTransaksi;
    private int idCustomer;
    private LocalDate tanggal;
    private double totalHarga;
    private String metodePembayaran;
    private String status;

    public Transaction(int idTransaksi, int idCustomer, LocalDate tanggal,
                       double totalHarga, String metodePembayaran, String status) {
        this.idTransaksi = idTransaksi;
        this.idCustomer = idCustomer;
        this.tanggal = tanggal;
        this.totalHarga = totalHarga;
        this.metodePembayaran = metodePembayaran;
        this.status = status;
    }

    public int getIdTransaksi() {
        return idTransaksi;
    }

    public int getIdCustomer() {
        return idCustomer;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public double getTotalHarga() {
        return totalHarga;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
