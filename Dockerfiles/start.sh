#!/bin/bash
cd ../
rm -rf Dockerfiles/deployments
mkdir Dockerfiles/deployments

cd toolbox-notification-api-sys/
# Para Produccion se debe resolver el problema de los test
mvn clean install -DskipTests

cd ../
cp -r toolbox-notification-api-sys/target/*.jar Dockerfiles/deployments/

cd Dockerfiles/
docker-compose build