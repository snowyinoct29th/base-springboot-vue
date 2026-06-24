#!/bin/bash
# 一键启动脚本 (Linux/Mac)
set -e

echo "==================================="
echo "  管理系统 - 一键启动"
echo "==================================="
echo ""

# 检查 Docker
if ! command -v docker &> /dev/null; then
    echo "❌ 未安装 Docker，请先安装: https://docs.docker.com/get-docker/"
    exit 1
fi

if ! docker compose version &> /dev/null; then
    echo "❌ 未安装 Docker Compose，请升级 Docker Desktop"
    exit 1
fi

echo "✅ Docker 环境正常"
echo ""
echo "🚀 正在启动服务（首次需要构建镜像，约3-5分钟）..."
echo ""

docker compose up -d --build

echo ""
echo "==================================="
echo "  ✅ 启动完成！"
echo "==================================="
echo ""
echo "  前端地址: http://localhost"
echo "  后端API:  http://localhost:8080"
echo "  API文档:  http://localhost:8080/doc.html"
echo ""
echo "  管理员账号: admin"
echo "  管理员密码: admin123"
echo ""
echo "  停止服务: docker compose down"
echo "==================================="
