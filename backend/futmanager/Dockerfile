# Estágio de Build: Utiliza uma imagem que já vem com Maven e JDK 21
FROM maven:3.9.6-eclipse-temurin-21 AS build

# Define o diretório de trabalho dentro do contêiner
WORKDIR /app

# Definir JAVA_HOME explicitamente com o caminho CORRETO que você encontrou: /opt/java/openjdk
ENV JAVA_HOME=/opt/java/openjdk
ENV PATH="$JAVA_HOME/bin:${PATH}"

# Copia o arquivo pom.xml para o diretório de trabalho
COPY pom.xml .

# Baixa as dependências do Maven (se elas ainda não estiverem no cache)
RUN mvn dependency:go-offline -B

# Copia todo o código fonte da sua aplicação para o diretório de trabalho
COPY src ./src

# Executa o build do Maven, gerando o JAR executável
RUN mvn clean package -Dmaven.test.skip=true

# Estágio de Execução: Usa uma imagem JRE 21 leve para rodar a aplicação
FROM eclipse-temurin:21-jre-jammy

# Define o diretório de trabalho dentro do contêiner
WORKDIR /app

# Copia o JAR compilado do estágio de build para o estágio de execução
# ATENÇÃO: Verifique o nome do JAR!
COPY --from=build /app/target/futmanager-0.0.1-SNAPSHOT.jar app.jar

# Expõe a porta que sua aplicação Spring Boot escuta (padrão 8081)
EXPOSE 8081

# Comando para iniciar a aplicação quando o contêiner for executado
ENTRYPOINT ["java", "-jar", "app.jar"]
