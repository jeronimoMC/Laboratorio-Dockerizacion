# Comandos Git Rápidos

## 🚀 Comandos Básicos

### Ver Estado
```powershell
git status
```

### Agregar Cambios
```powershell
# Agregar todos los archivos
git add .

# Agregar archivo específico
git add nombre-archivo.java
```

### Hacer Commit
```powershell
git commit -m "Descripción del cambio"
```

### Subir Cambios
```powershell
git push
```

### Ver Historial
```powershell
git log --oneline
```

## 📦 Configurar Repositorio Remoto (Primera Vez)

### GitHub
```powershell
git remote add origin https://github.com/TU_USUARIO/crud-videojuegos.git
git push -u origin main
```

### GitLab
```powershell
git remote add origin https://gitlab.com/TU_USUARIO/crud-videojuegos.git
git push -u origin main
```

## 🏷️ Versionado con Tags

### Crear Tag
```powershell
git tag -a v1.0.0 -m "Versión 1.0.0"
git push origin v1.0.0
```

### Ver Tags
```powershell
git tag
```

### Eliminar Tag
```powershell
git tag -d v1.0.0
git push origin --delete v1.0.0
```

## 🔄 Flujo de Trabajo Diario

```powershell
# 1. Ver qué cambió
git status

# 2. Agregar cambios
git add .

# 3. Hacer commit
git commit -m "Descripción clara del cambio"

# 4. Subir
git push
```

## 📋 Comandos Útiles

### Ver Diferencias
```powershell
git diff
```

### Ver Cambios de un Archivo
```powershell
git diff nombre-archivo.java
```

### Deshacer Cambios No Commiteados
```powershell
git checkout -- nombre-archivo.java
```

### Ver Remotos
```powershell
git remote -v
```

### Cambiar URL del Remoto
```powershell
git remote set-url origin https://github.com/NUEVO_USUARIO/crud-videojuegos.git
```

## 🎯 Ejemplos de Mensajes de Commit

```powershell
# Nueva funcionalidad
git commit -m "feat: Agregar búsqueda por plataforma"

# Corrección de bug
git commit -m "fix: Corregir validación de precio"

# Documentación
git commit -m "docs: Actualizar README con instrucciones"

# Refactorización
git commit -m "refactor: Mejorar estructura del servicio"

# Configuración
git commit -m "config: Actualizar configuración de Docker"
```

## 🔍 Ver Información

### Ver Último Commit
```powershell
git show
```

### Ver Historial Detallado
```powershell
git log
```

### Ver Historial Compacto
```powershell
git log --oneline --graph --all
```

## ⚠️ Comandos de Emergencia

### Deshacer Último Commit (mantener cambios)
```powershell
git reset --soft HEAD~1
```

### Deshacer Último Commit (eliminar cambios)
```powershell
git reset --hard HEAD~1
```

### Forzar Push (¡Cuidado!)
```powershell
git push --force
```

---

**Nota:** Para más detalles, consulta [GUIA_GIT.md](GUIA_GIT.md)

