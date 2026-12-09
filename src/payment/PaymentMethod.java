
package payment;

public interface PaymentMethod {

    String getNamaMetode();

    String prosesPembayaran(double total);
}
