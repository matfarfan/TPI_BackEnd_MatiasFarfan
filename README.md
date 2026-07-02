# Trabajo Práctico Integrador – Programación III

## Descripción

Este proyecto consiste en el desarrollo de una aplicación Java utilizando JPA (Jakarta Persistence API), Hibernate y base de datos H2.

El sistema permite administrar:

* Categorías
* Productos
* Usuarios
* Pedidos
* Reportes

La aplicación implementa operaciones CRUD, consultas JPQL, relaciones entre entidades, transacciones y baja lógica de registros.

---

# Tecnologías utilizadas

* Java 17+
* Jakarta Persistence (JPA)
* Hibernate ORM
* Base de datos H2
* Lombok
* Gradle

---

# Modelo de Datos

## Categoría

Representa una categoría de productos.

Atributos principales:

* nombre
* descripción

Relación:

* Una categoría posee múltiples productos.

---

## Producto

Representa un producto disponible para la venta.

Atributos principales:

* nombre
* precio
* descripción
* stock
* imagen
* disponible

---

## Usuario

Representa un usuario del sistema.

Atributos principales:

* nombre
* apellido
* mail
* celular
* contraseña
* rol

Relación:

* Un usuario puede tener múltiples pedidos.

---

## Pedido

Representa una compra realizada por un usuario.

Atributos principales:

* fecha
* estado
* forma de pago
* total

Relación:

* Un pedido posee múltiples detalles.

---

## DetallePedido

Representa cada producto incluido en un pedido.

Atributos principales:

* cantidad
* subtotal

Relación:

* Cada detalle referencia un producto.

---

# Funcionalidades Implementadas

## Gestión de Categorías

* Alta de categoría
* Modificación de categoría
* Baja lógica de categoría
* Listado de categorías activas

---

## Gestión de Productos

* Alta de producto
* Modificación de producto
* Baja lógica de producto
* Listado de productos activos
* Búsqueda de productos por categoría

---

## Gestión de Usuarios

* Alta de usuario
* Modificación de usuario
* Baja lógica de usuario
* Listado de usuarios activos
* Búsqueda de usuario por mail

---

## Gestión de Pedidos

### Alta de Pedido

Permite:

* Seleccionar usuario activo
* Seleccionar forma de pago
* Agregar múltiples productos
* Validar disponibilidad
* Validar stock
* Calcular subtotales
* Calcular total
* Actualizar stock automáticamente

Toda la operación se realiza dentro de una única transacción.

### Cambio de Estado

Estados disponibles:

* PENDIENTE
* CONFIRMADO
* TERMINADO
* CANCELADO

### Baja Lógica

Permite marcar pedidos como eliminados sin borrarlos físicamente.

### Consultas

* Listado de pedidos
* Pedidos por usuario
* Pedidos por estado

---

## Reportes

### Productos por Categoría

Muestra:

* ID
* Nombre
* Precio
* Stock

---

### Pedidos por Usuario

Muestra:

* ID
* Fecha
* Estado
* Forma de pago
* Total

---

### Pedidos por Estado

Muestra:

* ID
* Fecha
* Usuario
* Total

---

### Total Facturado

Calcula el total de ventas utilizando los pedidos con estado TERMINADO.

---

# Consultas JPQL Implementadas

## ProductoRepository

```java
buscarPorCategoria(Long categoriaId)
```

Obtiene los productos activos pertenecientes a una categoría.

## UsuarioRepository

```java
buscarPorMail(String mail)
```

Obtiene un usuario activo mediante su correo electrónico.

## PedidoRepository

```java
buscarPorUsuario(Long idUsuario)
```

Obtiene los pedidos activos de un usuario.

```java
buscarPorEstado(Estado estado)
```

Obtiene los pedidos activos filtrados por estado.

---

# Características Técnicas

* Uso de EntityManager por operación.
* Manejo de transacciones mediante begin(), commit() y rollback().
* Implementación de baja lógica utilizando el campo eliminado.
* Uso de Optional para búsquedas por ID.
* Uso de FetchType.LAZY en colecciones.
* Uso de CascadeType.ALL en relaciones principales.
* Cierre seguro de recursos mediante JPAUtil.close().

---

# Base de Datos

Motor utilizado:

H2 Database

Configuración:

```xml
jdbc:h2:file:./data/jpa_db
```

Persistencia configurada mediante:

```xml
persistence.xml
```

---

# Autor

Matías Gastón Farfán

Trabajo desarrollado para la materia Programación III.

Universidad Tecnológica Nacional (UTN) - Tecnicatura Universitaria en Programación.