package payment;

public class TransferBankPayment implements PaymentMethod {

    @Override
    public String getNamaMetode() {
        return "Transfer Bank";
    }

    @Override
    public String prosesPembayaran(double total) {
        return "Pembayaran Transfer Bank dipilih.\n"
                + "Total pembayaran: Rp " + String.format("%,.0f", total)
                + "\nSilakan lakukan transfer ke rekening Paperly.";
    }
}
