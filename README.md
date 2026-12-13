# Bài thi thực hành cuối kỳ – Mã nguồn mở (Lab 6-7-8-9)

Sinh viên: Bùi Minh Sơn

## Cấu trúc

```
oss-final-exam/
├── .github/workflows/        # GitHub Actions (CI/CD)
│   ├── deploy-php.yml        # PHP  -> InfinityFree (FTP)
│   ├── deploy-python.yml     # Python -> Render (deploy hook)
│   ├── deploy-node.yml       # Node -> Render (deploy hook)
│   ├── deploy-aspnet.yml     # ASP.NET -> MonsterASP.NET (FTPS)
│   └── docker-publish.yml    # Build & push image lên Docker Hub
├── cicd/                     # 4 ứng dụng đơn giản để deploy
│   ├── php-app/
│   ├── python-app/
│   ├── node-app/
│   └── aspnet-app/
└── docker/
    ├── project1-php5-apache-mysql/    # http://localhost:8081
    ├── project2-python-nginx-mongodb/ # http://localhost:8083
    ├── project3-java-mysql/           # http://localhost:8084
    └── microservice/                  # http://localhost:8080 (gateway)
```

## Chạy nhanh

```bash
cd docker/project1-php5-apache-mysql && docker compose up -d --build
cd docker/project2-python-nginx-mongodb && docker compose up -d --build
cd docker/project3-java-mysql && docker compose up -d --build
cd docker/microservice && docker compose up -d --build
```

Dừng: `docker compose down` (thêm `-v` để xoá luôn dữ liệu DB).

## Secrets cần tạo trên GitHub (Settings → Secrets and variables → Actions)

| Secret | Dùng cho |
|---|---|
| FTP_SERVER, FTP_USERNAME, FTP_PASSWORD | PHP → InfinityFree |
| RENDER_DEPLOY_HOOK_PYTHON | Python → Render |
| RENDER_DEPLOY_HOOK_NODE | Node → Render |
| ASP_FTP_SERVER, ASP_FTP_USERNAME, ASP_FTP_PASSWORD | ASP.NET → MonsterASP |
| DOCKERHUB_USERNAME, DOCKERHUB_TOKEN | Push image lên Docker Hub |
Ghi chu: phan Docker lam tren nhanh feature-docker
Sua tren GitHub de thu fetch/pull
