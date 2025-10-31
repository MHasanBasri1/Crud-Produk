<?php
include '../koneksi.php';

$id = $_POST['id'] ?? '';

$q = mysqli_query($conn, "SELECT foto_produk FROM produk WHERE id='$id'");
$old = mysqli_fetch_assoc($q)['foto_produk'] ?? '';

if ($old != '' && file_exists("../uploads/$old")) unlink("../uploads/$old");

if (mysqli_query($conn, "DELETE FROM produk WHERE id='$id'")) {
    echo json_encode(["status" => "success", "message" => "Produk berhasil dihapus"]);
} else {
    echo json_encode(["status" => "failed", "message" => mysqli_error($conn)]);
}
?>
