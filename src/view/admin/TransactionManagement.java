
package view.admin;

import model.Transaction;
import repository.TransactionRepository;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TransactionManagement extends JFrame {

    private TransactionRepository repository;
    private DefaultTableModel tableModel;
    private JTable transactionTable;

    public TransactionManagement() {
        repository = new TransactionRepository();

        setTitle("Paperly - Kelola Transaksi");
        setSize(950, 600);
setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
setLocationRelativeTo(null);

getContentPane().setBackground(new Color(248, 245, 236));

        JLabel title = new JLabel("KELOLA TRANSAKSI PAPERLY");
title.setFont(new Font("SansSerif", Font.BOLD, 22));
title.setForeground(new Color(52, 78, 65));
title.setHorizontalAlignment(JLabel.CENTER);
title.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        String[] columns = {
            "ID Transaksi", "ID Customer", "Tanggal",
            "Total Harga", "Metode Pembayaran", "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        transactionTable = new JTable(tableModel);
transactionTable.setRowHeight(30);
transactionTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
transactionTable.setForeground(new Color(52, 78, 65));
transactionTable.setGridColor(new Color(230, 232, 222));
transactionTable.setSelectionBackground(new Color(210, 226, 207));
transactionTable.setSelectionForeground(new Color(52, 78, 65));

transactionTable.getTableHeader().setBackground(new Color(143, 175, 145));
transactionTable.getTableHeader().setForeground(Color.WHITE);
transactionTable.getTableHeader().setFont(
        new Font("SansSerif", Font.BOLD, 13)
);
transactionTable.getTableHeader().setPreferredSize(new Dimension(0, 38));

        JButton refreshButton = new JButton("Refresh");
        JButton acceptButton = new JButton("Terima Transaksi");
	refreshButton.setBackground(new Color(143, 175, 145));
	refreshButton.setForeground(new Color(52, 78, 65));
	refreshButton.setFocusPainted(false);

	acceptButton.setBackground(new Color(52, 78, 65));
	acceptButton.setForeground(Color.WHITE);
	acceptButton.setFocusPainted(false);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(248, 245, 236));
	buttonPanel.setBorder(BorderFactory.createEmptyBorder(12, 10, 18, 10));
	buttonPanel.add(refreshButton);
	buttonPanel.add(acceptButton);

        add(title, BorderLayout.NORTH);
        add(new JScrollPane(transactionTable), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> loadTransactions());
        acceptButton.addActionListener(e -> acceptTransaction());

        loadTransactions();
        setVisible(true);
    }

    private void loadTransactions() {
        tableModel.setRowCount(0);

        try {
            List<Transaction> transactions =
                    repository.getAllTransactions();

            for (Transaction t : transactions) {
                tableModel.addRow(new Object[]{
                    t.getIdTransaksi(),
                    t.getIdCustomer(),
                    t.getTanggal(),
                    t.getTotalHarga(),
                    t.getMetodePembayaran(),
                    t.getStatus()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal memuat transaksi: " + e.getMessage());
        }
    }

    private void acceptTransaction() {
        int row = transactionTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih transaksi terlebih dahulu!");
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        String status = tableModel.getValueAt(row, 5).toString();

        if ("Diterima".equalsIgnoreCase(status)) {
            JOptionPane.showMessageDialog(this,
                    "Transaksi sudah diterima!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Yakin ingin menerima transaksi ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                repository.acceptTransaction(id);
                JOptionPane.showMessageDialog(this,
                        "Transaksi berhasil diterima!");
                loadTransactions();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this,
                        "Gagal menerima transaksi: " + e.getMessage());
            }
        }
    }
}
