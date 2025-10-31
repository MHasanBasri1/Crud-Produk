<?php include 'koneksi.php'; ?>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8">
    <title>Data Produk</title>
    <link rel="stylesheet" href="style.css">
    <script>
        // 🔄 auto-refresh setiap 5 detik
        setInterval(() => {
            window.location.reload();
        }, 5000);
    </script>
</head>
<body>
    <h1>📦 Data Produk</h1>
    <a href="tambah.php" class="btn">+ Tambah Produk</a>
    <table>
        <tr>
            <th>ID</th>
            <th>Foto</th>
            <th>Nama Produk</th>
            <th>Harga</th>
            <th>Aksi</th>
        </tr>
        <?php
        $result = mysqli_query($conn, "SELECT * FROM produk ORDER BY id DESC");
        while ($row = mysqli_fetch_assoc($result)) {
            echo "<tr>
                    <td>{$row['id']}</td>
                    <td><img src='uploads/{$row['foto_produk']}' width='70'></td>
                    <td>{$row['nama_produk']}</td>
                    <td>Rp " . number_format($row['harga'], 0, ',', '.') . "</td>
                    <td>
                        <a href='edit.php?id={$row['id']}' class='btn-edit'>Edit</a>
                        <a href='api/delete_produk.php?id={$row['id']}' class='btn-delete' onclick='return confirm(\"Yakin hapus?\")'>Hapus</a>
                    </td>
                  </tr>";
        }
        ?>
    </table>
</body>
</html>
