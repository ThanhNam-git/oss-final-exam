package vn.oss;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Project 3 – Java 17 + MySQL 8.
 * Web server có sẵn trong JDK (com.sun.net.httpserver), không cần framework.
 */
public class App {

    private static final String DB_URL = env("DB_URL",
            "jdbc:mysql://db:3306/shop?useUnicode=true&characterEncoding=utf8&allowPublicKeyRetrieval=true&useSSL=false");
    private static final String DB_USER = env("DB_USER", "student");
    private static final String DB_PASS = env("DB_PASS", "student123");

    public static void main(String[] args) throws Exception {
        waitForDatabase();
        int port = Integer.parseInt(env("PORT", "8080"));
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", App::handle);
        server.start();
        System.out.println("Java app chạy tại cổng " + port);
    }

    private static void handle(HttpExchange ex) throws IOException {
        try {
            if ("POST".equals(ex.getRequestMethod())) {
                String body = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                String name = "", price = "0";
                for (String pair : body.split("&")) {
                    String[] kv = pair.split("=", 2);
                    if (kv.length < 2) continue;
                    String v = URLDecoder.decode(kv[1], StandardCharsets.UTF_8);
                    if (kv[0].equals("name")) name = v;
                    if (kv[0].equals("price")) price = v;
                }
                try (Connection c = connect();
                     PreparedStatement ps = c.prepareStatement("INSERT INTO products(name, price) VALUES (?, ?)")) {
                    ps.setString(1, name);
                    ps.setInt(2, Integer.parseInt(price.isBlank() ? "0" : price));
                    ps.executeUpdate();
                }
                ex.getResponseHeaders().add("Location", "./"); // tương đối: chạy được sau gateway /java/
                ex.sendResponseHeaders(303, -1);
                ex.close();
                return;
            }
            send(ex, 200, page());
        } catch (Exception e) {
            send(ex, 500, "<h3>Lỗi: " + escape(e.getMessage()) + "</h3>");
        }
    }

    private static String page() throws SQLException {
        StringBuilder rows = new StringBuilder();
        String version;
        try (Connection c = connect()) {
            version = c.getMetaData().getDatabaseProductVersion();
            try (ResultSet rs = c.createStatement().executeQuery("SELECT id, name, price FROM products ORDER BY id")) {
                while (rs.next()) {
                    rows.append("<tr><td>").append(rs.getInt("id"))
                        .append("</td><td>").append(escape(rs.getString("name")))
                        .append("</td><td>").append(rs.getInt("price")).append("</td></tr>");
                }
            }
        }
        return "<!DOCTYPE html><html lang='vi'><head><meta charset='UTF-8'><title>Project 3 – Java + MySQL</title></head>"
             + "<body style='font-family: Arial; max-width: 640px; margin: 30px auto'>"
             + "<h1>Project 3: Java " + System.getProperty("java.version") + " + MySQL " + version + "</h1>"
             + "<form method='post'><input name='name' placeholder='Tên sản phẩm' required> "
             + "<input name='price' type='number' placeholder='Giá' required> <button>Thêm</button></form>"
             + "<table border='1' cellpadding='6' style='margin-top:16px;border-collapse:collapse'>"
             + "<tr><th>ID</th><th>Tên</th><th>Giá</th></tr>" + rows + "</table></body></html>";
    }

    private static Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    /** MySQL cần vài chục giây để khởi động lần đầu: thử lại tối đa 30 lần. */
    private static void waitForDatabase() throws InterruptedException {
        for (int i = 1; i <= 30; i++) {
            try (Connection c = connect()) {
                System.out.println("Đã kết nối MySQL");
                return;
            } catch (SQLException e) {
                System.out.println("Đợi MySQL... lần " + i);
                Thread.sleep(2000);
            }
        }
        System.out.println("Không kết nối được MySQL, vẫn khởi động web server");
    }

    private static void send(HttpExchange ex, int code, String html) throws IOException {
        byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
        ex.sendResponseHeaders(code, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }

    private static String escape(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private static String env(String key, String def) {
        String v = System.getenv(key);
        return (v == null || v.isBlank()) ? def : v;
    }
}
