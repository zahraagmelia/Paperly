package model;

public class CartItem {

    private Product product;
    private int jumlah;

    public CartItem(Product product, int jumlah) {
        this.product = product;
        this.jumlah = jumlah;
    }

    public Product getProduct() {
        return product;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getSubtotal() {
        return product.getHarga() * jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }
}