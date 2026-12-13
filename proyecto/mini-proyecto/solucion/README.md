# Solución de referencia — Mini proyecto «Tienda»

Material docente. La guía del estudiante está en [`../guia/guia-mini-proyecto.md`](../guia/guia-mini-proyecto.md).

Tienda por consola con `Producto`: registrar, listar, buscar, cambiar precio, eliminar y vender,
con las mismas capas que el proyecto final. Esta es la versión final, con MySQL.

## Cómo ejecutar

Requiere JDK 17 o superior y Docker.

```bash
cd curso-java/proyecto/mini-proyecto/solucion
docker compose up -d        # esperar a "healthy" en: docker compose ps
javac -d out $(find src/main/java -name "*.java")
java -cp "out:lib/mysql-connector-j-8.3.0.jar" com.tienda.Principal
```

En Windows el separador del *classpath* es `;`. MySQL usa el puerto `3307`, así que puede estar
levantado a la vez que el del proyecto final.

Para probar sin Docker, cambia en `Principal` `new ProductoDAO()` por
`new RepositorioProductosMemoria()`.
