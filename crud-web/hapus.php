<?php
include 'koneksi.php';
$id = $_GET['id'];

$q = mysqli_query($conn, "SELECT foto_produk FROM produk WHERE id='$id'");
$d = mysqli_fetch_assoc($q);
if ($d['foto_produk'] != '' && file_exists("uploads/" . $d['foto_produk'])) {
    unlink("uploads/" . $d['foto_produk']);
}

mysqli_query($conn, "DELETE FROM produk WHERE id='$id'");
header("Location: index.php");
?>
