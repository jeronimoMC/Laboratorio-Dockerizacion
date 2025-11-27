# 📦 Resumen Rápido: Exportar y Ejecutar en Otro Ordenador

## 🚀 Método Rápido (Recomendado)

### En el Ordenador Origen:

```powershell
# 1. Exportar la imagen (automático con script)
.\exportar-imagen.ps1

# O manualmente:
docker save crud-videojuegos-spring-app:latest -o spring-videojuegos.tar
Compress-Archive -Path spring-videojuegos.tar -DestinationPath spring-videojuegos.tar.gz

# 2. (Opcional) Exportar base de datos
.\exportar-base-datos.ps1

# 3. Copiar estos archivos:
#    - spring-videojuegos.tar.gz
#    - docker-compose.import.yml (o docker-compose.yml)
#    - Dockerfile
#    - backup-videojuegos.sql (si exportaste la BD)
```

### En el Ordenador Destino:

```powershell
# 1. Importar la imagen (automático con script)
.\importar-imagen.ps1

# O manualmente:
Expand-Archive -Path spring-videojuegos.tar.gz -DestinationPath .
docker load -i spring-videojuegos.tar

# 2. Usar docker-compose.import.yml (o renombrarlo a docker-compose.yml)
docker-compose -f docker-compose.import.yml up -d

# 3. (Opcional) Importar base de datos
.\importar-base-datos.ps1

# 4. Verificar
docker-compose ps
curl http://localhost:8080/api/videojuegos
```

## 📋 Archivos Necesarios

### Mínimos (solo imagen):
- ✅ `spring-videojuegos.tar.gz` (imagen exportada)
- ✅ `docker-compose.import.yml` (configuración)
- ✅ `Dockerfile` (opcional, solo si quieres reconstruir)

### Completos (con datos):
- ✅ Todo lo anterior +
- ✅ `backup-videojuegos.sql` (backup de la base de datos)

## ⚡ Comandos de Una Línea

### Exportar todo:
```powershell
.\exportar-imagen.ps1; .\exportar-base-datos.ps1
```

### Importar todo:
```powershell
.\importar-imagen.ps1; docker-compose -f docker-compose.import.yml up -d; Start-Sleep -Seconds 10; .\importar-base-datos.ps1
```

## 🔍 Verificación Rápida

```powershell
# Ver imágenes
docker images | Select-String "crud-videojuegos"

# Ver contenedores
docker-compose ps

# Probar API
curl http://localhost:8080/api/videojuegos

# Ver datos en MySQL
docker exec mysql-videojuegos mysql -u root -prootpassword videojuegos_db -e "SELECT COUNT(*) FROM videojuegos;"
```

## 📚 Documentación Completa

Para más detalles, consulta: [EXPORTAR_IMAGENES.md](EXPORTAR_IMAGENES.md)

