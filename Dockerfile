# 1. Frontend: Vite build into frontend/dist
FROM node:24-alpine AS frontend
WORKDIR /app/frontend
COPY frontend/package.json frontend/package-lock.json ./
RUN npm ci
COPY frontend/ ./
RUN npm run build

# 2. Backend: fat jar with the frontend bundled in as static resources
FROM eclipse-temurin:25-jdk AS backend
WORKDIR /app
COPY gradlew settings.gradle.kts ./
COPY gradle ./gradle
COPY backend/build.gradle.kts ./backend/
COPY frontend/build.gradle.kts ./frontend/
# Resolve dependencies in their own layer so code changes don't re-download them.
RUN ./gradlew :backend:dependencies --no-daemon -q > /dev/null
COPY backend/src ./backend/src
COPY --from=frontend /app/frontend/dist ./frontend/dist
# The frontend stage already built dist; skip npm so this image needs no Node.
RUN ./gradlew :backend:buildFatJar -x :frontend:npmBuild --no-daemon -q

# 3. Runtime
FROM eclipse-temurin:25-jre
RUN useradd --system --no-create-home app
USER app
WORKDIR /app
COPY --from=backend /app/backend/build/libs/hottest-climb-all.jar app.jar
# Blank disables /admin; the "admin" development default must never reach a deployment.
ENV ADMIN_PASSWORD=""
EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "app.jar"]
