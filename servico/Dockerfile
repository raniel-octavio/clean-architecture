# 1. Imagem base com Java
FROM quay.io/quarkus/ubi-quarkus-micro-image:latest

# 2. Diretório de trabalho
WORKDIR /work/

# 3. Copiar o jar gerado pelo Maven
COPY target/*-runner.jar /work/application.jar

# 4. Expor a porta do microserviço
EXPOSE 8082

# 5. Comando para rodar o app
CMD ["java","-jar","application.jar"]
