# 1. 使用 Node 18 镜像（根据你之前的截图要求）
FROM node:18-alpine

# 2. 设置容器内的工作目录
WORKDIR /app

# 3. 配置 npm 国内镜像源，加速安装
RUN npm config set registry https://registry.npmmirror.com

# 4. 复制 package.json 和 lock 文件
COPY package*.json ./

# 5. 安装依赖
RUN npm install

# 6. 复制前端所有源代码到容器
COPY . .

# 7. 暴露 Vite 默认端口
EXPOSE 5173

# 8. 启动开发服务器
# 注意：添加 --host 0.0.0.0 是为了让 Docker 容器外的浏览器能访问
CMD ["npm", "run", "dev", "--", "--host", "0.0.0.0"]