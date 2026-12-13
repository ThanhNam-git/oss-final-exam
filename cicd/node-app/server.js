// Ứng dụng Node.js (Express) đơn giản – deploy lên Render bằng GitHub Actions
const express = require("express");

const app = express();
const PORT = process.env.PORT || 3000; // Render tự cấp biến PORT
const VERSION = "v1.0"; // Đổi số này rồi push để kiểm tra deploy

app.get("/", (req, res) => {
  res.send(`
    <h1>Xin chào từ Node.js!</h1>
    <p>Phiên bản: <b>${VERSION}</b></p>
    <p>Node: ${process.version}</p>
    <p>Giờ server: ${new Date().toLocaleString("vi-VN")}</p>
  `);
});

app.get("/health", (req, res) => res.json({ status: "ok", version: VERSION }));

// Chỉ listen khi chạy trực tiếp (để file test có thể import app)
if (require.main === module) {
  app.listen(PORT, () => console.log(`Server chạy tại http://localhost:${PORT}`));
}

module.exports = app;
