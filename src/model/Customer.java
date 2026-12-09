package model;

public class Customer {

    private int idCustomer;
    private String username;
    private String password;
    private String namaCustomer;

    public Customer(int idCustomer, String username,
                    String password, String namaCustomer) {
        this.idCustomer = idCustomer;
        this.username = username;
        this.password = password;
        this.namaCustomer = namaCustomer;
    }

    public int getIdCustomer() {
        return idCustomer;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getNamaCustomer() {
        return namaCustomer;
    }
}