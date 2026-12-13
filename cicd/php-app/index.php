<?php
// Ứng dụng PHP đơn giản – deploy lên InfinityFree bằng GitHub Actions (FTP)
$version = "v1.1-github";           // Đổi số này rồi push để kiểm tra deploy
$time    = date("d/m/Y H:i:s");
?>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>PHP App – CI/CD</title>
    <style>
        body { font-family: Arial, sans-serif; max-width: 640px; margin: 40px auto; }
        .box { border: 1px solid #ccc; border-radius: 8px; padding: 16px 24px; }
    </style>
</head>
<body>
<div class="box">
    <h1>Xin chào từ PHP!</h1>
    <p>Phiên bản: <b><?php echo $version; ?></b></p>
    <p>Phiên bản PHP trên hosting: <?php echo phpversion(); ?></p>
    <p>Giờ server: <?php echo $time; ?></p>
    <p>Sinh viên: Lý Thanh Nam – Bài thi Mã nguồn mở</p>
</div>
</body>
</html>
