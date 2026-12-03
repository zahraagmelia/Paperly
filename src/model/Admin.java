
package model;

public class Admin {

    private int idAdmin;
    private String username;
    private String password;
    private String namaAdmin;

    public Admin(int idAdmin, String username, String password, String namaAdmin) {
        this.idAdmin = idAdmin;
        this.username = username;
        this.password = password;
        this.namaAdmin = namaAdmin;
    }

    public int getIdAdmin() {
        return idAdmin;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getNamaAdmin() {
        return namaAdmin;
    }
}
