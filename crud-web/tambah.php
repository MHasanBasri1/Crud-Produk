<?php include 'koneksi.php'; ?>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8">
    <title>Tambah Produk</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<h2>Tambah Produk</h2>
<form action="api/insert_produk.php" method="POST" enctype="multipart/form-data">
    <label>Nama Produk:</label>
    <input type="text" name="nama_produk" required>

    <label>Harga:</label>
    <input type="number" name="harga" required>

    <label>Foto:</label>
    <input type="file" name="foto_produk" accept="image/*">

    <button type="submit">Simpan</button>
    <a href="index.php" class="btn-cancel">Batal</a>
</form>
</body>
</html>
