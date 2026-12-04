# MypeInventario: guía del proyecto

MypeInventario es una aplicación web de inventario y ventas para pequeños comercios. Usa Java 25, Spring Boot, Spring MVC, Thymeleaf, Spring Data JPA y H2. El proyecto separa entidades de dominio, repositorios, servicios, fachadas y controladores web.

## Requisitos y ejecución

- JDK 25 y Maven 3.9 o el wrapper `mvnw.cmd`.
- Desde la raíz del proyecto: `mvn clean verify`.
- Para iniciar con datos de muestra: `mvn spring-boot:run "-Dspring-boot.run.profiles=demo"`.
- Abrir `http://localhost:8080/login`.
- Cuenta de demostración: `demo@mypeinventario.pe` / `demo12345`. Estas credenciales solo existen cuando se activa el perfil `demo`.

La configuración predeterminada usa H2 **en memoria** y recrea el esquema al iniciar. Los datos se pierden al detener la aplicación. El perfil `demo` carga un comerciante, dos tiendas, catálogo, proveedores, compras, ventas y alertas. No se debe usar esa cuenta de ejemplo como cuenta real.

## Flujos disponibles

Después de ingresar, se elige una tienda. La interfaz permite administrar categorías, marcas, productos, variantes, clientes y proveedores; registrar compras y ventas; hacer ajustes y tomas físicas de inventario; atender alertas y consultar reportes. Una devolución repone unidades y queda en el historial de la venta; **no** registra un reembolso ni modifica el total original.

Las ventas, compras y devoluciones registran movimientos de inventario. Las alertas de stock se emiten al confirmar la transacción. Los reportes muestran ventas, productos más vendidos, categorías y variantes sin rotación.

## Verificación y documentación técnica

| Comando | Resultado esperado |
| --- | --- |
| `mvn clean verify` | Compilación, pruebas y reporte JaCoCo en `target/site/jacoco/index.html`. |
| `mvn javadoc:javadoc` | Javadoc HTML en `target/reports/apidocs/index.html`. |

Las reglas de negocio, parámetros, excepciones y relaciones se explican en el Javadoc de las interfaces de servicio y clases clave. Para el mapa de paquetes y la aplicación concreta de SOLID y patrones, ver [Arquitectura y SOLID](docs/arquitectura-y-solid.md). Para exponer el sistema de principio a fin, ver [Demostración](docs/demostracion.md).
