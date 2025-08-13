# Imagen base de solo JRE para producción
FROM public.ecr.aws/docker/library/eclipse-temurin:19-jre-alpine
WORKDIR /app

# Copia el JAR compilado desde la carpeta deployments
COPY deployments/*.jar application.jar

# Ejecuta la aplicación
CMD ["java", "-Dspring.profiles.active=${SPRING_PROFILES_ACTIVE}", "-jar", "application.jar"]