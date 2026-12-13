<?php
// Project 1 – PHP 5.6 + Apache + MySQL 5.7
$host = getenv('DB_HOST') ? getenv('DB_HOST') : 'db';
$user = getenv('DB_USER') ? getenv('DB_USER') : 'student';
$pass = getenv('DB_PASS') ? getenv('DB_PASS') : 'student123';
$name = getenv('DB_NAME') ? getenv('DB_NAME') : 'qlsv';

$conn = @new mysqli($host, $user, $pass, $name);
if ($conn->connect_error) {
    die('<h3>Chưa kết nối được MySQL (đợi DB khởi động ~20 giây rồi F5): '
        . htmlspecialchars($conn->connect_error) . '</h3>');
}
$conn->set_charset('utf8mb4');

// Thêm sinh viên khi submit form
if ($_SERVER['REQUEST_METHOD'] === 'POST' && !empty($_POST['ho_ten'])) {
    $stmt = $conn->prepare('INSERT INTO sinhvien (ho_ten, lop) VALUES (?, ?)');
    $stmt->bind_param('ss', $_POST['ho_ten'], $_POST['lop']);
    $stmt->execute();
    header('Location: ./'); // tương đối: chạy được cả sau gateway /php/
    exit;
}

$result = $conn->query('SELECT id, ho_ten, lop FROM sinhvien ORDER BY id');
?>
<!DOCTYPE html>
<html lang="vi">
<head><meta charset="UTF-8"><title>Project 1 – PHP 5 + MySQL</title></head>
<body style="font-family: Arial; max-width: 640px; margin: 30px auto">
<h1>Project 1: PHP <?php echo phpversion(); ?> + Apache + MySQL</h1>
<p>MySQL server: <?php echo $conn->server_info; ?></p>

<form method="post">
    <input name="ho_ten" placeholder="Họ tên" required>
    <input name="lop" placeholder="Lớp" required>
    <button type="submit">Thêm</button>
</form>

<table border="1" cellpadding="6" style="margin-top: 16px; border-collapse: collapse">
    <tr><th>ID</th><th>Họ tên</th><th>Lớp</th></tr>
    <?php while ($row = $result->fetch_assoc()) { ?>
        <tr>
            <td><?php echo $row['id']; ?></td>
            <td><?php echo htmlspecialchars($row['ho_ten']); ?></td>
            <td><?php echo htmlspecialchars($row['lop']); ?></td>
        </tr>
    <?php } ?>
</table>
</body>
</html>
