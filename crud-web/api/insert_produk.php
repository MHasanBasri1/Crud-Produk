<?php
include '../koneksi.php';

$nama = $_POST['nama_produk'] ?? '';
$harga = $_POST['harga'] ?? '';
$foto = '';

if (isset($_FILES['foto_produk'])) {
    $tmp_name = $_FILES['foto_produk']['tmp_name'];
    $foto = time() . '_' . basename($_FILES['foto_produk']['name']);
    move_uploaded_file($tmp_name, "../uploads/" . $foto);
}

$query = "INSERT INTO produk (nama_produk, harga, foto_produk) VALUES ('$nama', '$harga', '$foto')";
if (mysqli_query($conn, $query)) {
    // Jika dikirim lewat browser (bukan dari Android)
    if (!empty($_SERVER['HTTP_REFERER'])) {
        header("Location: ../index.php?status=sukses");
        exit;
    } else {
        echo json_encode(["status" => "success", "message" => "Produk berhasil ditambahkan"]);
    }
} else {
    if (!empty($_SERVER['HTTP_REFERER'])) {
        header("Location: ../index.php?status=gagal");
        exit;
    } else {
        echo json_encode(["status" => "failed", "message" => mysqli_error($conn)]);
    }
}

?>
