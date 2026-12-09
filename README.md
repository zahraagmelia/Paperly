# PAPERLY
### Your Everyday Stationery Store

## Deskripsi
Paperly adalah aplikasi toko alat tulis online berbasis Java yang dibuat untuk memudahkan pelanggan dalam membeli berbagai kebutuhan alat tulis dan perlengkapan sekolah maupun kuliah.

Aplikasi ini memiliki dua jenis pengguna, yaitu Admin dan Customer.

## Fitur Aplikasi

### Admin
- Login Admin.
- Melihat dan mengelola produk.
- Menambah produk.
- Mengedit produk.
- Menghapus produk.
- Melihat transaksi pelanggan.
- Menerima transaksi pelanggan.

### Customer
- Registrasi akun.
- Login Customer.
- Melihat daftar produk.
- Menambahkan produk ke keranjang.
- Melakukan checkout.
- Memilih metode pembayaran.
- Melihat riwayat pembelian.
- Melihat invoice transaksi.

## Teknologi yang Digunakan
- Java
- Java Swing
- SQLite
- SQLite JDBC

## Struktur Folder
```text
Paperly/
├── database/
├── lib/
│   └── sqlite-jdbc-3.51.1.1.jar
├── src/
│   ├── model/
│   ├── repository/
│   ├── view/
│   │   ├── admin/
│   │   └── customer/
│   └── Main.java
├── .gitignore
└── README.md
```

## Cara Menjalankan Program

1. Pastikan Java JDK sudah terinstal.
2. Buka terminal pada folder utama Paperly.
3. Compile program menggunakan perintah:

```powershell
javac -cp "lib/*" -d out src/Main.java src/model/*.java src/repository/*.java src/view/admin/*.java src/view/customer/*.java
```

4. Jalankan program menggunakan perintah:

```powershell
java -cp "lib/*;out" Main
```

## Database
Paperly menggunakan SQLite sebagai database untuk menyimpan data Admin, Customer, Produk, dan Transaksi.

Database akan dibuat pada folder `database`.

## Repository GitHub
https://github.com/zahraagmelia/Paperly.git