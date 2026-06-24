@echo off
chcp 65001 >nul
echo ===================================
echo   管理系统 - 一键启动
echo ===================================
echo.

where docker >nul 2>nul
if %errorlevel% neq 0 (
    echo ❌ 未安装 Docker，请先安装: https://docs.docker.com/get-docker/
    pause
    exit /b 1
)

echo ✅ Docker 环境正常
echo.
echo 🚀 正在启动服务（首次需要构建镜像，约3-5分钟）...
echo.

docker compose up -d --build

echo.
echo ===================================
echo   ✅ 启动完成！
echo ===================================
echo.
echo   前端地址: http://localhost
echo   后端API:  http://localhost:8080
echo   API文档:  http://localhost:8080/doc.html
echo.
echo   管理员账号: admin
echo   管理员密码: admin123
echo.
echo   停止服务: docker compose down
echo ===================================
pause
