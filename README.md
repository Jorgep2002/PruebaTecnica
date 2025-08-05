# 📦 API de Gestión de Inventario

Esta API fue desarrollada como parte de una **Prueba Técnica** para implementar la lógica de negocio y pruebas unitarias de un sistema de gestión de inventario, enfocada en el manejo de ventas y control de stock.

---

## 🚀 Ejecución con Docker Compose

La aplicación está preparada para ejecutarse en un contenedor Docker usando **Docker Compose**, sin necesidad de instalar Java o Gradle en el equipo local.

### 1. Construir y levantar la aplicación
```bash
docker compose up --build
```

### 2. Acceso a la API
- Puerto expuesto: **8085**
- URL base: `http://localhost:8085`

---

## 📌 Endpoints

### 1️⃣ Crear producto
**URL:** `POST http://localhost:8085/inventario/productos`  
**Body (JSON):**
```json
{
  "id": "producto1",
  "nombreProducto": "Telefono",
  "montoTotalProducto": 20,
  "precioProducto": 200000
}
```
**Respuesta exitosa:**
```json
{
  "message": "Producto 'Telefono' creado con stock inicial: 20",
  "data": {
    "id": "producto1",
    "nombreProducto": "Telefono",
    "montoTotalProducto": 20,
    "precioProducto": 200000
  }
}
```

---

### 2️⃣ Registrar venta
**URL:** `POST http://localhost:8085/inventario/ventas`  
**Body (JSON):**
```json
{
  "productoId": "producto1",
  "cantidad": 1
}
```
**Respuesta exitosa:**
```json
{
  "message": "Venta registrada. Stock actual del producto 'Telefono': 19",
  "data": {
    "id": 1,
    "productoId": "producto1",
    "cantidad": 1
  }
}
```

---

## 🛠 Estructura de código y buenas prácticas

El código sigue principios de **Clean Code** y separación por capas:

- **Controller** → Maneja las peticiones HTTP (`InventarioController`)
- **Service** → Contiene la lógica de negocio (`InventarioService`)
- **Repository** → Acceso a datos con Spring Data JPA (`ProductoRepository`, `RegistroVentaRepository`)
- **DTOs** → Transferencia de datos entre capas (`ProductoDTO`, `RegistroVentaDTO`)
- **Modelos** → Entidades JPA (`Producto`, `RegistroVenta`)
- **Manejo de errores** → Implementación centralizada con `GlobalExceptionHandler` y excepciones de negocio (`BusinessException` + `InventarioErrores`)

---

## ⚠️ Manejo de errores

Se implementó un sistema de errores con códigos y mensajes claros:

| Código HTTP | Código de error | Mensaje                        |
|-------------|-----------------|--------------------------------|
| 400         | 1001            | Cantidad inválida              |
| 404         | 1002            | Producto no encontrado         |
| 422         | 1003            | Stock insuficiente             |
| 400         | 1004            | Producto ya existe             |

---

## ✅ Casos de uso implementados y probados

1. **Venta Exitosa**
    - Stock inicial: 20
    - Venta: 5 unidades
    - Stock final: 15
    - Registro de venta creado

2. **Venta fallida por stock insuficiente**
    - Stock inicial: 10
    - Venta: 11 unidades
    - Operación rechazada
    - Stock sin cambios
    - No se registra la venta

3. **Venta que agota el stock exacto**
    - Stock inicial: 1
    - Venta: 1 unidad
    - Stock final: 0
    - Registro de venta creado

---

## 🧪 Pruebas unitarias

Se realizaron **pruebas unitarias con JUnit 5 y Mockito** siguiendo el patrón AAA (Arrange, Act, Assert) para los 3 casos de uso:

- `ventaExitosa()`
- `ventaFallidaPorStockInsuficiente()`
- `ventaQueAgotaStockExacto()`

Cada prueba valida:
- Mensajes de respuesta
- Cambios en el stock
- Creación o no de registros de venta
- Que el flujo respete las reglas de negocio

---

## 📜 Comandos de prueba con cURL

### Crear producto
```bash
curl -X POST "http://localhost:8085/inventario/productos"      -H "Content-Type: application/json"      -d '{
           "id": "producto1",
           "nombreProducto": "Telefono",
           "montoTotalProducto": 20,
           "precioProducto": 200000
         }'
```

### Registrar venta
```bash
curl -X POST "http://localhost:8085/inventario/ventas"      -H "Content-Type: application/json"      -d '{
           "productoId": "producto1",
           "cantidad": 1
         }'
```

---

## 📦 Tecnologías usadas

- **Java 21**
- **Spring Boot 3.5.4**
- **Gradle**
- **Spring Data JPA**
- **H2 Database** (en memoria)
- **Lombok**
- **ModelMapper**
- **JUnit 5**
- **Mockito**
- **Docker / Docker Compose**

---

## 📄 Licencia
Este proyecto es de uso interno para fines de evaluación técnica.
