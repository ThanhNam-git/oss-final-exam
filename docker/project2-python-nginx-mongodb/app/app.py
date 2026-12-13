"""Project 2 – Python Flask + MongoDB, chạy sau Nginx (reverse proxy)."""
import os
import socket

from flask import Flask, redirect, render_template_string, request
from pymongo import MongoClient

app = Flask(__name__)
client = MongoClient(os.getenv("MONGO_URL", "mongodb://mongo:27017"), serverSelectionTimeoutMS=3000)
db = client[os.getenv("MONGO_DB", "todo_db")]

PAGE = """
<!DOCTYPE html>
<html lang="vi"><head><meta charset="UTF-8"><title>Project 2 – Python + Nginx + MongoDB</title></head>
<body style="font-family: Arial; max-width: 640px; margin: 30px auto">
  <h1>Project 2: Flask + Nginx + MongoDB</h1>
  <p>Container xử lý request: <b>{{ host }}</b></p>
  <form method="post" action="add">
    <input name="title" placeholder="Việc cần làm" required>
    <button type="submit">Thêm</button>
  </form>
  <ul>
  {% for t in todos %}<li>{{ t.title }}</li>{% endfor %}
  </ul>
</body></html>
"""


@app.route("/")
def index():
    todos = list(db.todos.find().sort("_id", 1))
    return render_template_string(PAGE, todos=todos, host=socket.gethostname())


@app.route("/add", methods=["POST"])
def add():
    db.todos.insert_one({"title": request.form["title"]})
    return redirect("./")  # đường dẫn tương đối: chạy được cả khi nằm sau gateway /python/


@app.route("/health")
def health():
    client.admin.command("ping")
    return {"status": "ok"}


if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000)
