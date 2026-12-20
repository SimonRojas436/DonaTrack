# syntax=docker/dockerfile:1
# ===================================================================
# Dockerfile multi-stage para el proyecto multimódulo DonaTrack.
# Uso: docker build --build-arg MODULE=<modulo> -t donatrack/<modulo> .
# Modulos validos: autenticacion-service, donaciones-service,
#                  notificaciones-service, incentivos-service,
#                  logistica-service, frontend-service
# ===================================================================

# ---------- Stage 1: Build con Maven ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /build

# Copiar primero los POMs para aprovechar la caché de dependencias
COPY pom.xml .
COPY common-lib/pom.xml common-lib/pom.xml
COPY autenticacion-service/pom.xml autenticacion-service/pom.xml
COPY donaciones-service/pom.xml donaciones-service/pom.xml
COPY incentivos-service/pom.xml incentivos-service/pom.xml
COPY logistica-service/pom.xml logistica-service/pom.xml
COPY notificaciones-service/pom.xml notificaciones-service/pom.xml
COPY frontend-service/pom.xml frontend-service/pom.xml
COPY gateway-service/pom.xml gateway-service/pom.xml
COPY discovery-service/pom.xml discovery-service/pom.xml

RUN mvn -B -q dependency:go-offline -Dmaven.test.skip=true || true

# Copiar el código fuente y compilar solo el módulo indicado (y sus dependencias)
COPY . .

ARG MODULE
RUN mvn -B -q -Dmaven.test.skip=true -pl ${MODULE} -am package

# ---------- Stage 2: Runtime con JRE ----------
FROM eclipse-temurin:21-jre
WORKDIR /app

ARG MODULE
COPY --from=build /build/${MODULE}/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
