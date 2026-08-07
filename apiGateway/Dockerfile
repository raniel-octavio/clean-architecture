# ---------- Stage 1: build ----------
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /build

# Copia primeiro só o pom.xml para aproveitar cache de dependências
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Agora copia o restante do código e builda
COPY src ./src
RUN mvn package -DskipTests -B

# ---------- Stage 2: runtime ----------
FROM registry.access.redhat.com/ubi8/openjdk-17-runtime:1.20

WORKDIR /work/

# Copia a estrutura fast-jar gerada no stage de build
COPY --from=build --chown=185 /build/target/quarkus-app/lib/ /work/lib/
COPY --from=build --chown=185 /build/target/quarkus-app/*.jar /work/
COPY --from=build --chown=185 /build/target/quarkus-app/app/ /work/app/
COPY --from=build --chown=185 /build/target/quarkus-app/quarkus/ /work/quarkus/

EXPOSE 8080

USER 185

ENV JAVA_OPTS="-Dquarkus.http.host=0.0.0.0"

CMD ["java", "-jar", "/work/quarkus-run.jar"]