// Test đơn giản không cần thư viện: khởi động app, gọi /health, kiểm tra kết quả
const http = require("http");
const app = require("./server");

const server = app.listen(0, () => {
  const port = server.address().port;
  http.get(`http://localhost:${port}/health`, (res) => {
    let body = "";
    res.on("data", (c) => (body += c));
    res.on("end", () => {
      server.close();
      const data = JSON.parse(body);
      if (res.statusCode === 200 && data.status === "ok") {
        console.log("TEST PASSED");
        process.exit(0);
      }
      console.error("TEST FAILED", res.statusCode, body);
      process.exit(1);
    });
  });
});
