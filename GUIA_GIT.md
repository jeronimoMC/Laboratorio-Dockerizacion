# Guía: Subir Proyecto a Repositorio Git

Esta guía te ayudará a subir tu proyecto a un repositorio Git (GitHub, GitLab, Bitbucket, etc.) con versionado adecuado.

## 📋 Pasos para Subir el Proyecto

### Paso 1: Verificar Estado Actual

```powershell
git status
```

Deberías ver los archivos que están listos para ser agregados.

### Paso 2: Agregar Todos los Archivos

```powershell
# Agregar todos los archivos (excepto los del .gitignore)
git add .

# Verificar qué se agregó
git status
```

### Paso 3: Hacer el Commit Inicial

```powershell
git commit -m "Initial commit: CRUD Videojuegos con Spring Boot, MySQL y Docker

- Aplicación CRUD completa para gestión de videojuegos
- Spring Boot 3.3.2 con Java 23
- MySQL 8.0 con Docker
- API REST con validaciones
- Dockerizado con Docker Compose
- Inicialización automática de datos"
```

### Paso 4: Crear Repositorio Remoto

#### Opción A: GitHub

1. Ve a https://github.com
2. Clic en "New repository" o "+" → "New repository"
3. Nombre: `crud-videojuegos` (o el que prefieras)
4. Descripción: "Aplicación CRUD para gestión de videojuegos con Spring Boot, MySQL y Docker"
5. **NO** marques "Initialize with README" (ya tienes uno)
6. Clic en "Create repository"

#### Opción B: GitLab

1. Ve a https://gitlab.com
2. Clic en "New project" → "Create blank project"
3. Nombre: `crud-videojuegos`
4. Visibilidad: Private o Public (según prefieras)
5. Clic en "Create project"

#### Opción C: Bitbucket

1. Ve a https://bitbucket.org
2. Clic en "Create" → "Repository"
3. Nombre: `crud-videojuegos`
4. Clic en "Create repository"

### Paso 5: Conectar con el Repositorio Remoto

**Para GitHub:**
```powershell
# Reemplaza TU_USUARIO con tu usuario de GitHub
git remote add origin https://github.com/TU_USUARIO/crud-videojuegos.git

# O si usas SSH:
git remote add origin git@github.com:TU_USUARIO/crud-videojuegos.git
```

**Para GitLab:**
```powershell
git remote add origin https://gitlab.com/TU_USUARIO/crud-videojuegos.git
```

**Para Bitbucket:**
```powershell
git remote add origin https://bitbucket.org/TU_USUARIO/crud-videojuegos.git
```

### Paso 6: Verificar la Conexión Remota

```powershell
git remote -v
```

Deberías ver algo como:
```
origin  https://github.com/TU_USUARIO/crud-videojuegos.git (fetch)
origin  https://github.com/TU_USUARIO/crud-videojuegos.git (push)
```

### Paso 7: Subir el Código

```powershell
# Primera vez (establecer upstream)
git push -u origin main

# O si tu rama se llama master:
git push -u origin master
```

Si te pide autenticación:
- **GitHub:** Usa un Personal Access Token (no tu contraseña)
- **GitLab:** Usa tu contraseña o un token
- **Bitbucket:** Usa tu contraseña o un token

### Paso 8: Verificar en el Navegador

Ve a tu repositorio en el navegador y verifica que todos los archivos se subieron correctamente.

## 🔐 Autenticación con GitHub

Si usas GitHub, necesitas un Personal Access Token:

1. Ve a GitHub → Settings → Developer settings → Personal access tokens → Tokens (classic)
2. Clic en "Generate new token (classic)"
3. Nombre: "crud-videojuegos"
4. Selecciona scopes: `repo` (todos los permisos de repositorio)
5. Clic en "Generate token"
6. **Copia el token** (solo se muestra una vez)
7. Úsalo como contraseña cuando Git te pida autenticación

## 📝 Comandos Git Útiles

### Ver Estado
```powershell
git status
```

### Ver Historial
```powershell
git log --oneline
```

### Ver Diferencias
```powershell
git diff
```

### Agregar Cambios
```powershell
git add .
git commit -m "Descripción de los cambios"
git push
```

### Crear una Nueva Versión (Tag)
```powershell
# Crear tag para versión 1.0.0
git tag -a v1.0.0 -m "Versión 1.0.0 - Release inicial"

# Subir el tag
git push origin v1.0.0
```

### Ver Tags
```powershell
git tag
```

## 🏷️ Versionado con Tags

Para versionar tu proyecto:

```powershell
# Versión 1.0.0 (Release inicial)
git tag -a v1.0.0 -m "Versión 1.0.0 - Release inicial"
git push origin v1.0.0

# Versión 1.1.0 (Nueva funcionalidad)
git tag -a v1.1.0 -m "Versión 1.1.0 - Agregada nueva funcionalidad"
git push origin v1.1.0

# Versión 1.0.1 (Bug fix)
git tag -a v1.0.1 -m "Versión 1.0.1 - Corrección de bugs"
git push origin v1.0.1
```

## 📋 Checklist Antes de Subir

- [ ] `.gitignore` configurado correctamente
- [ ] No hay archivos sensibles (contraseñas, tokens) en el código
- [ ] `README.md` actualizado
- [ ] Todos los archivos necesarios están incluidos
- [ ] Archivos compilados (`target/`) están en `.gitignore`
- [ ] Archivos de IDE (`.idea/`, `.vscode/`) están en `.gitignore`
- [ ] Commit inicial hecho
- [ ] Repositorio remoto creado
- [ ] Conexión remota configurada
- [ ] Código subido exitosamente

## 🔒 Seguridad

**IMPORTANTE:** Antes de subir, verifica que NO incluyas:

- ❌ Contraseñas en código
- ❌ Tokens de API
- ❌ Archivos `.env` con credenciales
- ❌ Claves privadas
- ❌ Datos sensibles

Si accidentalmente subiste algo sensible:
1. Elimínalo del historial con `git filter-branch` o `git filter-repo`
2. Cambia las credenciales comprometidas
3. Considera hacer el repositorio privado

## 🚀 Comandos Rápidos (Resumen)

```powershell
# 1. Agregar archivos
git add .

# 2. Commit
git commit -m "Initial commit: CRUD Videojuegos"

# 3. Agregar remoto (solo primera vez)
git remote add origin https://github.com/TU_USUARIO/crud-videojuegos.git

# 4. Subir
git push -u origin main

# 5. Para futuros cambios
git add .
git commit -m "Descripción del cambio"
git push
```

---

**¡Listo! Tu proyecto está versionado y en el repositorio remoto.** 🎉

