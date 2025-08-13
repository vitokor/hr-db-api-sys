#!/bin/bash

# Definir la nueva etiqueta para las imágenes
NEW_TAG="1.0.0-dev"
REGISTRY_IP="212.227.90.178:5000" 

# imágenes a retaggear
IMAGES=(
  "toolbox-notification-api-sys:latest"
)

# Bucle para retaggear y subir cada imagen
for IMAGE in "${IMAGES[@]}"; do
  # Extraer nombre e imagen sin la ruta (por ejemplo, alfresco-content-app)
  IMAGE_NAME=$(echo $IMAGE | awk -F'/' '{print $NF}')
  IMAGE_TAG=$(echo $IMAGE_NAME | awk -F':' '{print $2}')
  IMAGE_NAME=$(echo $IMAGE_NAME | awk -F':' '{print $1}')
  NEW_IMAGE_NAME=$IMAGE_NAME
  
  echo "----> Retaggeando $IMAGE"
  docker tag $IMAGE $REGISTRY_IP/$NEW_IMAGE_NAME:$NEW_TAG
  
  echo "----> Subiendo $NEW_IMAGE_NAME:$NEW_TAG al registry en $REGISTRY_IP"
  docker push $REGISTRY_IP/$NEW_IMAGE_NAME:$NEW_TAG
done

echo "Proceso de retaggeo y subida completado."
