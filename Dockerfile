# ============================
# Stage 1: Build
# ============================
FROM gradle:8.5-jdk17 AS build
WORKDIR /app
COPY . .
RUN ./gradlew :composeApp:wasmJsBrowserDistribution --no-daemon

# ============================
# Stage 2: Nginx Serve
# ============================
FROM nginx:alpine

# Copy built application
COPY --from=build /app/composeApp/build/dist/wasmJs/productionExecutable /usr/share/nginx/html

# Copy custom nginx config
COPY nginx.conf /etc/nginx/nginx.conf

EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]