<?php 
include 'koneksi.php';
$id = $_GET['id'];
$data = mysqli_fetch_assoc(mysqli_query($conn, "SELECT * FROM produk WHERE id='$id'"));
?>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8">
    <title>Edit Produk</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<h2>Edit Produk</h2>
<form action="api/update_produk.php" method="POST" enctype="multipart/form-data">
    <input type="hidden" name="id" value="<?= $data['id'] ?>">
    <input type="hidden" name="foto_lama" value="<?= $data['foto_produk'] ?>">

    <label>Nama Produk:</label>
    <input type="text" name="nama_produk" value="<?= $data['nama_produk'] ?>" required>

    <label>Harga:</label>
    <input type="number" name="harga" value="<?= $data['harga'] ?>" required>

    <label>Foto Lama:</label><br>
    <img src="uploads/<?= $data['foto_produk'] ?>" width="100"><br>

    <label>Ganti Foto (opsional):</label>
    <input type="file" name="foto_produk" accept="image/*">

    <button type="submit">Update</button>
    <a href="index.php" class="btn-cancel">Batal</a>
</form>
</body>
</html>
