from app import app


def test_home():
    client = app.test_client()
    res = client.get("/")
    assert res.status_code == 200
    assert "Flask" in res.get_data(as_text=True)


def test_health():
    client = app.test_client()
    res = client.get("/health")
    assert res.get_json()["status"] == "ok"
