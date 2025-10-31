<?php
include '../koneksi.php';

header('Content-Type: application/json');

$query = mysqli_query($conn, "SELECT * FROM produk ORDER BY id DESC");
$data = [];

while ($row = mysqli_fetch_assoc($query)) {
    // tambahkan URL gambar biar bisa diakses Android
    $row['foto_url'] = "http://" . $_SERVER['HTTP_HOST'] . "/crud_produk/uploads/" . $row['foto_produk'];
    $data[] = $row;
}

echo json_encode($data);
?>
