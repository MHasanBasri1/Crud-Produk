<?php
include '../koneksi.php';

$id = $_POST['id'] ?? '';
$nama = $_POST['nama_produk'] ?? '';
$harga = $_POST['harga'] ?? '';
$foto = '';

$q = mysqli_query($conn, "SELECT foto_produk FROM produk WHERE id='$id'");
$old = mysqli_fetch_assoc($q)['foto_produk'] ?? '';

if (isset($_FILES['foto_produk']) && $_FILES['foto_produk']['name'] != '') {
    $tmp_name = $_FILES['foto_produk']['tmp_name'];
    $foto = time() . '_' . basename($_FILES['foto_produk']['name']);
    move_uploaded_file($tmp_name, "../uploads/" . $foto);

    if ($old != '' && file_exists("../uploads/$old")) unlink("../uploads/$old");
} else {
    $foto = $old;
}

$query = "UPDATE produk SET nama_produk='$nama', harga='$harga', foto_produk='$foto' WHERE id='$id'";
if (mysqli_query($conn, $query)) {
    echo json_encode(["status" => "success", "message" => "Produk berhasil diupdate"]);
} else {
    echo json_encode(["status" => "failed", "message" => mysqli_error($conn)]);
}
?>
