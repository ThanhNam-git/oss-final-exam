// Ứng dụng ASP.NET Core (Minimal API) – deploy lên MonsterASP.NET bằng GitHub Actions (FTP)
var builder = WebApplication.CreateBuilder(args);
var app = builder.Build();

const string Version = "v1.0"; // Đổi số này rồi push để kiểm tra deploy

app.MapGet("/", () => Results.Content($"""
    <html><head><meta charset="utf-8"><title>ASP.NET App</title></head>
    <body>
      <h1>Xin chào từ ASP.NET Core!</h1>
      <p>Phiên bản: <b>{Version}</b></p>
      <p>.NET: {Environment.Version}</p>
      <p>Giờ server: {DateTime.Now:dd/MM/yyyy HH:mm:ss}</p>
    </body></html>
    """, "text/html; charset=utf-8"));

app.MapGet("/health", () => Results.Json(new { status = "ok", version = Version }));

app.Run();
