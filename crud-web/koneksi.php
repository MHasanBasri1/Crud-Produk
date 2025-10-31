<?php
$host = "localhost";
$port = "3307";
$user = "root";
$pass = "root";
$db   = "db_produk";

$conn = mysqli_connect($host, $user, $pass, $db, $port);

if (!$conn) {
    die("Koneksi gagal: " . mysqli_connect_error());
} else {
    // echo "✅ Koneksi berhasil ke MySQL port 3307";
}
?>
